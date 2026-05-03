package io.github.payment.demo.service.model.order;

import lombok.Builder;

/**
 * Service command item for creating an order.
 */
@Builder
public record CreateOrderItemCommand(String sku, String name, int quantity, long unitPrice) {
}
