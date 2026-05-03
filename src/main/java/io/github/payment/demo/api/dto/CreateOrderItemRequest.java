package io.github.payment.demo.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Request item used when creating an order.
 */
public record CreateOrderItemRequest(
        @NotBlank String sku,
        @NotBlank String name,
        @Min(1) int quantity,
        @Min(1) long unitPrice
) {
}
