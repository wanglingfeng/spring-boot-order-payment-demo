package io.github.payment.demo.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * Request body for creating an order.
 */
public record CreateOrderRequest(
        @NotBlank String customerId,
        String currency,
        @NotEmpty List<@Valid CreateOrderItemRequest> items
) {

    /**
     * Applies the demo default currency when the client omits it.
     */
    public CreateOrderRequest {
        if (currency == null || currency.isBlank()) {
            currency = "USD";
        }
    }
}
