package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;

/**
 * Verifies payment provider callbacks.
 */
public interface PaymentVerifier {

    /**
     * Verifies one payment callback command.
     */
    void verify(PaymentCallbackCommand command);
}
