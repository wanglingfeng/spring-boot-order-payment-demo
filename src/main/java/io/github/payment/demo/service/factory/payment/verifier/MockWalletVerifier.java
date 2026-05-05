package io.github.payment.demo.service.factory.payment.verifier;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.interfaces.PaymentProviderVerifier;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Mock wallet payment verifier.
 */
@Component
public class MockWalletVerifier implements PaymentProviderVerifier {

    private final String callbackSecret;

    /**
     * Creates the verifier with the demo callback secret.
     */
    public MockWalletVerifier(@Value("${demo.payment.callback-secret}") String callbackSecret) {
        this.callbackSecret = callbackSecret;
    }

    /**
     * Routes wallet callbacks to this verifier.
     */
    @Override
    public PaymentProvider provider() {
        return PaymentProvider.MOCK_WALLET;
    }

    /**
     * Verifies the mock wallet callback.
     */
    @Override
    public void verify(PaymentCallbackCommand command) {
        String callbackSignature = command.signature();
        if (callbackSignature == null || callbackSignature.isBlank()) {
            throw new BusinessException("Wallet payment callback signature is required");
        }

        if (!"wallet-signature".equals(callbackSignature) && !callbackSecret.equals(callbackSignature)) {
            throw new BusinessException("Invalid MOCK_WALLET payment callback signature");
        }
    }
}
