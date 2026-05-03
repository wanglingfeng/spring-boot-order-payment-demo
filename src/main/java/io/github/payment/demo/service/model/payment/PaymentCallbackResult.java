package io.github.payment.demo.service.model.payment;

import lombok.Builder;

/**
 * Result returned after handling a payment callback.
 */
@Builder
public record PaymentCallbackResult(boolean accepted, String message) {
}
