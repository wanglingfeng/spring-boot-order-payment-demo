package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;

/**
 * Application service for payment-facing use cases.
 */
public interface PaymentApplicationService {

    /**
     * Starts payment for an order.
     */
    PaymentTransaction startPayment(String orderNo, PaymentProvider provider);

    /**
     * Handles a provider callback.
     */
    PaymentCallbackResult handleCallback(PaymentCallbackCommand command);
}
