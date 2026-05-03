package io.github.payment.demo.service.flow.impl.payment;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.db.convert.payment.PaymentCallbackLogEntityConvert;
import io.github.payment.demo.db.convert.payment.PaymentTransactionEntityConvert;
import io.github.payment.demo.db.entity.payment.PaymentTransactionEntity;
import io.github.payment.demo.db.repository.payment.PaymentCallbackLogRepository;
import io.github.payment.demo.db.repository.payment.PaymentTransactionRepository;
import io.github.payment.demo.service.context.flow.payment.PaymentCallbackContext;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import io.github.payment.demo.service.domain.payment.PaymentCallbackLog;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.interfaces.IdempotencyService;
import io.github.payment.demo.service.interfaces.PaymentVerifier;
import io.github.payment.demo.service.model.order.OrderPersistType;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;

/**
 * Handles the core payment callback workflow.
 */
@Component
@RequiredArgsConstructor
public class HandlePaymentCallbackCmp extends AbstractFlowComponent<PaymentCallbackContext> {

    private final PaymentVerifier paymentVerifier;
    private final IdempotencyService idempotencyService;
    private final PaymentTransactionRepository paymentTransactionRepository;
    private final PaymentCallbackLogRepository callbackLogRepository;

    /**
     * Verifies, records, and applies a provider callback.
     */
    @Override
    protected void doExecute(PaymentCallbackContext context) {
        PaymentCallbackCommand command = context.getCallbackCommand();
        paymentVerifier.verify(command);
        validateOrder(context, command);
        loadTransaction(context, command);
        if (!recordCallback(context, command)) {
            return;
        }
        applyPaymentResult(context, command);
    }

    /**
     * Checks callback amount and currency against the loaded order.
     */
    private void validateOrder(PaymentCallbackContext context, PaymentCallbackCommand command) {
        if (context.getOrder().getAmount() != command.amount()) {
            throw new BusinessException("Payment amount mismatch");
        }
        if (!context.getOrder().getCurrency().equals(command.currency())) {
            throw new BusinessException("Payment currency mismatch");
        }
    }

    /**
     * Loads the latest payment transaction for the callback order.
     */
    private void loadTransaction(PaymentCallbackContext context, PaymentCallbackCommand command) {
        PaymentTransactionEntity transaction = paymentTransactionRepository
                .findFirstByOrderNoOrderByIdDesc(command.orderNo())
                .orElseThrow(() -> new BusinessException("Payment transaction not found: " + command.orderNo()));
        context.setTransaction(PaymentTransactionEntityConvert.toDomain(transaction));
    }

    /**
     * Records the callback and returns whether it is the first callback.
     */
    private boolean recordCallback(PaymentCallbackContext context, PaymentCallbackCommand command) {
        // Record before applying result so provider retries have an explicit audit and idempotency decision.
        boolean firstCallback = idempotencyService.tryStart(command.idempotencyKey());
        context.setFirstCallback(firstCallback);
        PaymentCallbackLog callbackLog = PaymentCallbackLog.builder()
                .idempotencyKey(command.idempotencyKey())
                .provider(command.provider())
                .providerTransactionId(command.providerTransactionId())
                .orderNo(command.orderNo())
                .accepted(firstCallback)
                .payload(command.toString())
                .createdAt(Instant.now())
                .build();
        callbackLogRepository.save(PaymentCallbackLogEntityConvert.toEntity(callbackLog));
        if (firstCallback) {
            return true;
        }

        context.setResult(PaymentCallbackResult.builder()
                .accepted(false)
                .message("Duplicate callback ignored")
                .build());
        context.setJumpOut(true);
        return false;
    }

    /**
     * Applies the provider result to the transaction and order.
     */
    private void applyPaymentResult(PaymentCallbackContext context, PaymentCallbackCommand command) {
        if (command.status() == PaymentStatus.SUCCESS) {
            context.getTransaction().markSuccess(command.providerTransactionId());
            paymentTransactionRepository.save(PaymentTransactionEntityConvert.toEntity(context.getTransaction()));
            context.getOrder().setPayStatus(PayStatus.PAID);
            context.getOrder().setPaidTime(LocalDateTime.now());
            context.setOrderPersistType(OrderPersistType.UPDATE);
            context.setResult(PaymentCallbackResult.builder()
                    .accepted(true)
                    .message("Payment accepted")
                    .build());
            return;
        }

        context.getTransaction().markFailed(command.providerTransactionId());
        paymentTransactionRepository.save(PaymentTransactionEntityConvert.toEntity(context.getTransaction()));
        context.setResult(PaymentCallbackResult.builder()
                .accepted(true)
                .message("Payment failed")
                .build());
    }
}
