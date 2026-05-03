package io.github.payment.demo.api.dto;

import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import lombok.Builder;

import java.util.List;

/**
 * API view of an order.
 */
@Builder
public record OrderResponse(
        Long id,
        String orderNo,
        String customerId,
        long totalAmount,
        String currency,
        PayStatus status,
        java.time.LocalDateTime createdAt,
        List<OrderItemResponse> items
) {

    /**
     * Builds an API response from a domain order.
     */
    public static OrderResponse from(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNo(order.getOrderNo())
                .customerId(order.getCustomerId())
                .totalAmount(order.getAmount())
                .currency(order.getCurrency())
                .status(order.getPayStatus())
                .createdAt(order.getCreateTime())
                .items(order.getItemList().stream().map(OrderItemResponse::from).toList())
                .build();
    }
}
