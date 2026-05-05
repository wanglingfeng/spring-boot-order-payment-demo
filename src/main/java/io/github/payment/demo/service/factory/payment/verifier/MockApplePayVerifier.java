package io.github.payment.demo.service.factory.payment.verifier;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.interfaces.PaymentProviderVerifier;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Mock Apple Pay verifier.
 */
@Component
public class MockApplePayVerifier implements PaymentProviderVerifier {

    private final String callbackSecret;

    /**
     * Creates the verifier with the demo callback secret.
     */
    public MockApplePayVerifier(@Value("${demo.payment.callback-secret}") String callbackSecret) {
        this.callbackSecret = callbackSecret;
    }

    /**
     * Routes Apple Pay callbacks to this verifier.
     */
    @Override
    public PaymentProvider provider() {
        return PaymentProvider.MOCK_APPLE_PAY;
    }

    /**
     * Verifies the mock Apple Pay callback.
     */
    @Override
    public void verify(PaymentCallbackCommand command) {
        // Real Apple Pay/App Store handling usually validates the receipt and queries Apple's order status API.
        String callbackSignature = command.signature();
        if (callbackSignature == null || callbackSignature.isBlank()) {
            throw new BusinessException("Apple Pay callback signature is required");
        }

        if (!"apple-pay-signature".equals(callbackSignature) && !callbackSecret.equals(callbackSignature)) {
            throw new BusinessException("Invalid MOCK_APPLE_PAY payment callback signature");
        }
    }
}
