package io.github.payment.demo.service.model.payment;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import lombok.Builder;

/**
 * Normalized payment callback command.
 */
@Builder
public record PaymentCallbackCommand(
        PaymentProvider provider,
        String providerTransactionId,
        String orderNo,
        long amount,
        String currency,
        PaymentStatus status,
        String signature
) {

    /**
     * Builds an idempotency key for provider retries.
     */
    public String idempotencyKey() {
        return provider + ":" + providerTransactionId + ":" + status;
    }
}
