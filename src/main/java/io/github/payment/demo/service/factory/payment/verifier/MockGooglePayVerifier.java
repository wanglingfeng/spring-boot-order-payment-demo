package io.github.payment.demo.service.factory.payment.verifier;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.interfaces.PaymentProviderVerifier;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Mock Google Pay verifier.
 */
@Component
public class MockGooglePayVerifier implements PaymentProviderVerifier {

    private final String callbackSecret;

    /**
     * Creates the verifier with the demo callback secret.
     */
    public MockGooglePayVerifier(@Value("${demo.payment.callback-secret}") String callbackSecret) {
        this.callbackSecret = callbackSecret;
    }

    /**
     * Routes Google Pay callbacks to this verifier.
     */
    @Override
    public PaymentProvider provider() {
        return PaymentProvider.MOCK_GOOGLE_PAY;
    }

    /**
     * Verifies the mock Google Pay callback.
     */
    @Override
    public void verify(PaymentCallbackCommand command) {
        // Real Google Pay handling usually verifies the token and then queries the purchase/order API.
        String callbackSignature = command.signature();
        if (callbackSignature == null || callbackSignature.isBlank()) {
            throw new BusinessException("Google Pay callback signature is required");
        }

        if (!"google-pay-signature".equals(callbackSignature) && !callbackSecret.equals(callbackSignature)) {
            throw new BusinessException("Invalid MOCK_GOOGLE_PAY payment callback signature");
        }
    }
}
