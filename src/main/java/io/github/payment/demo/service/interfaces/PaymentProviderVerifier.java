package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.factory.base.FactoryProcessor;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;

/**
 * Provider-specific payment verifier used by the payment verifier factory.
 */
public interface PaymentProviderVerifier extends FactoryProcessor<PaymentProvider, PaymentCallbackCommand> {

    /**
     * Returns the provider handled by this verifier.
     */
    PaymentProvider provider();

    /**
     * Verifies one provider callback command.
     */
    void verify(PaymentCallbackCommand command);

    /**
     * Adapts provider to the generic factory key.
     */
    @Override
    default PaymentProvider key() {
        return provider();
    }

    /**
     * Adapts verify to the generic factory processor method.
     */
    @Override
    default void process(PaymentCallbackCommand command) {
        verify(command);
    }
}
