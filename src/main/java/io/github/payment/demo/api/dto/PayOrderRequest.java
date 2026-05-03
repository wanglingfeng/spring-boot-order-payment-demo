package io.github.payment.demo.api.dto;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import jakarta.validation.constraints.NotNull;

/**
 * Request body for starting payment.
 */
public record PayOrderRequest(@NotNull PaymentProvider provider) {
}
