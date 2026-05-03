package io.github.payment.demo.api.dto;

import io.github.payment.demo.service.domain.order.OrderItem;
import lombok.Builder;

/**
 * API view of an order item.
 */
@Builder
public record OrderItemResponse(String sku, String name, int quantity, long unitPrice) {

    /**
     * Builds an API response from a domain item.
     */
    public static OrderItemResponse from(OrderItem item) {
        return OrderItemResponse.builder()
                .sku(item.getSku())
                .name(item.getName())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .build();
    }
}
