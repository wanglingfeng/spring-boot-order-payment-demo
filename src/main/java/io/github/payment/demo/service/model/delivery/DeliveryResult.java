package io.github.payment.demo.service.model.delivery;

import io.github.payment.demo.service.domain.delivery.enums.DeliveryStatus;
import lombok.Builder;

/**
 * Result returned after a delivery attempt.
 */
@Builder
public record DeliveryResult(DeliveryStatus status, String message) {
}
