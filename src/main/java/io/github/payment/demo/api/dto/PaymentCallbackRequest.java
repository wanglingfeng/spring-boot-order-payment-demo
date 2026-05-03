package io.github.payment.demo.api.dto;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request body used to simulate a provider payment callback.
 */
public record PaymentCallbackRequest(
        @NotNull PaymentProvider provider,
        @NotBlank String providerTransactionId,
        @NotBlank String orderNo,
        @Min(1) long amount,
        @NotBlank String currency,
        @NotNull PaymentStatus status,
        @NotBlank String signature
) {
}
