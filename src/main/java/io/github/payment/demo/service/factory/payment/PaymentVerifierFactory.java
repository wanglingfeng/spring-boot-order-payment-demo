package io.github.payment.demo.service.factory.payment;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.factory.base.BaseFactory;
import io.github.payment.demo.service.interfaces.PaymentProviderVerifier;
import io.github.payment.demo.service.interfaces.PaymentVerifier;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Routes payment verification to the provider-specific processor.
 */
@Component
public class PaymentVerifierFactory extends BaseFactory<PaymentProvider, PaymentCallbackCommand> implements PaymentVerifier {

    /**
     * Builds the factory from all provider verifiers.
     */
    public PaymentVerifierFactory(List<PaymentProviderVerifier> processorList) {
        super(processorList);
    }

    /**
     * Verifies a callback using its payment provider.
     */
    @Override
    public void verify(PaymentCallbackCommand command) {
        execute(command.provider(), command);
    }
}
