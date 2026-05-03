package io.github.payment.demo.service.factory.payment;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import io.github.payment.demo.service.factory.payment.verifier.MockApplePayVerifier;
import io.github.payment.demo.service.factory.payment.verifier.MockGooglePayVerifier;
import io.github.payment.demo.service.factory.payment.verifier.MockWalletVerifier;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaymentVerifierFactoryTest {

    private final PaymentVerifierFactory verifierFactory = new PaymentVerifierFactory(List.of(
            new MockWalletVerifier("demo-secret"),
            new MockGooglePayVerifier("demo-secret"),
            new MockApplePayVerifier("demo-secret")
    ));

    @Test
    void shouldRouteToWalletProcessor() {
        assertThatCode(() -> verifierFactory.verify(callback(PaymentProvider.MOCK_WALLET, "wallet-signature")))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldRouteToGooglePayProcessor() {
        assertThatCode(() -> verifierFactory.verify(callback(PaymentProvider.MOCK_GOOGLE_PAY, "google-pay-signature")))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldRouteToApplePayProcessor() {
        assertThatCode(() -> verifierFactory.verify(callback(PaymentProvider.MOCK_APPLE_PAY, "apple-pay-signature")))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldRejectSignatureFromAnotherProvider() {
        assertThatThrownBy(() -> verifierFactory.verify(callback(PaymentProvider.MOCK_GOOGLE_PAY, "apple-pay-signature")))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Invalid MOCK_GOOGLE_PAY payment callback signature");
    }

    @Test
    void shouldAcceptSharedDemoSecret() {
        assertThatCode(() -> verifierFactory.verify(callback(PaymentProvider.MOCK_WALLET, "demo-secret")))
                .doesNotThrowAnyException();
    }

    private PaymentCallbackCommand callback(PaymentProvider provider, String signature) {
        return PaymentCallbackCommand.builder()
                .provider(provider)
                .providerTransactionId("tx-1")
                .orderNo("OD10001")
                .amount(1000)
                .currency("USD")
                .status(PaymentStatus.SUCCESS)
                .signature(signature)
                .build();
    }
}
