package io.github.payment.demo.service.impl;

import io.github.payment.demo.service.context.flow.payment.PaymentCallbackContext;
import io.github.payment.demo.service.context.flow.payment.StartPaymentContext;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.interfaces.PaymentApplicationService;
import io.github.payment.demo.service.interfaces.PaymentTradeService;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default payment application service.
 */
@Service
@RequiredArgsConstructor
public class PaymentApplicationServiceImpl implements PaymentApplicationService {

    private final PaymentTradeService paymentTradeService;

    /**
     * Starts payment and returns the created transaction.
     */
    @Transactional
    @Override
    public PaymentTransaction startPayment(String orderNo, PaymentProvider provider) {
        StartPaymentContext context = StartPaymentContext.builder()
                .orderNo(orderNo)
                .provider(provider)
                .build();
        paymentTradeService.startPayment(context);
        return context.getTransaction();
    }

    /**
     * Handles a normalized provider callback.
     */
    @Transactional
    @Override
    public PaymentCallbackResult handleCallback(PaymentCallbackCommand command) {
        PaymentCallbackContext context = PaymentCallbackContext.builder()
                .orderNo(command.orderNo())
                .callbackCommand(command)
                .build();
        paymentTradeService.handleCallback(context);
        return context.getResult();
    }
}
