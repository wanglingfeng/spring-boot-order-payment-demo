package io.github.payment.demo.service.flow.impl.payment;

import io.github.payment.demo.db.convert.payment.PaymentTransactionEntityConvert;
import io.github.payment.demo.db.repository.payment.PaymentTransactionRepository;
import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.context.flow.payment.StartPaymentContext;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Creates a pending payment transaction for an order.
 */
@Component
@RequiredArgsConstructor
public class CreatePaymentTransactionCmp extends AbstractFlowComponent<StartPaymentContext> {

    private final PaymentTransactionRepository paymentTransactionRepository;

    /**
     * Builds and saves the pending transaction.
     */
    @Override
    protected void doExecute(StartPaymentContext context) {
        Order order = context.getOrder();
        Instant now = Instant.now();
        PaymentTransaction transaction = PaymentTransaction.builder()
                .orderNo(order.getOrderNo())
                .provider(context.getProvider())
                .amount(order.getAmount())
                .currency(order.getCurrency())
                .status(PaymentStatus.PENDING)
                .createdAt(now)
                .updatedAt(now)
                .build();
        context.setTransaction(PaymentTransactionEntityConvert.toDomain(
                paymentTransactionRepository.save(PaymentTransactionEntityConvert.toEntity(transaction))));
    }
}
