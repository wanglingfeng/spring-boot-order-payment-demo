package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.context.flow.payment.PaymentCallbackContext;
import io.github.payment.demo.service.context.flow.payment.StartPaymentContext;

/**
 * Trade service for payment flow execution.
 */
public interface PaymentTradeService {

    /**
     * Executes the start payment flow.
     */
    void startPayment(StartPaymentContext context);

    /**
     * Executes the callback flow.
     */
    void handleCallback(PaymentCallbackContext context);
}
