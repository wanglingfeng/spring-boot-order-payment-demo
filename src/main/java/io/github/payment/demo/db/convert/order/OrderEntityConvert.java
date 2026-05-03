package io.github.payment.demo.db.convert.order;

import io.github.payment.demo.db.entity.order.OrderEntity;
import io.github.payment.demo.db.entity.order.OrderItemEntity;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.OrderItem;
import io.github.payment.demo.service.domain.order.enums.OrderType;
import io.github.payment.demo.service.domain.order.enums.PayStatus;

import java.util.List;

/**
 * Converts order domain objects and JPA entities.
 */
public class OrderEntityConvert {

    private OrderEntityConvert() {
    }

    /**
     * Converts an order entity to a domain object.
     */
    public static Order toDomain(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        List<OrderItem> itemList = entity.getItemList().stream()
                .map(OrderEntityConvert::toDomainItem)
                .toList();
        return Order.builder()
                .id(entity.getId())
                .orderNo(entity.getOrderNo())
                .customerId(entity.getCustomerId())
                .customerIp(entity.getCustomerIp())
                .device(entity.getDevice())
                .amount(entity.getAmount())
                .count(entity.getCount())
                .currency(entity.getCurrency())
                .payStatus(PayStatus.fromCode(entity.getPayStatus()))
                .orderType(OrderType.fromCode(entity.getOrderType()))
                .paidTime(entity.getPaidTime())
                .createTime(entity.getCreateTime())
                .updateTime(entity.getUpdateTime())
                .itemList(itemList)
                .build();
    }

    /**
     * Converts a new domain order to an entity.
     */
    public static OrderEntity toEntity(Order order) {
        OrderEntity entity = OrderEntity.builder()
                .id(order.getId() <= 0 ? null : order.getId())
                .orderNo(order.getOrderNo())
                .customerId(order.getCustomerId())
                .customerIp(order.getCustomerIp())
                .device(order.getDevice())
                .amount(order.getAmount())
                .count(order.getCount())
                .currency(order.getCurrency())
                .payStatus(order.getPayStatus().getCode())
                .orderType(order.getOrderType().getCode())
                .paidTime(order.getPaidTime())
                .createTime(order.getCreateTime())
                .updateTime(order.getUpdateTime())
                .build();
        List<OrderItemEntity> itemList = order.getItemList().stream()
                .map(item -> toEntityItem(entity, item))
                .toList();
        entity.getItemList().addAll(itemList);
        return entity;
    }

    /**
     * Copies mutable domain fields to an existing entity.
     */
    public static void copyToEntity(Order order, OrderEntity entity) {
        entity.setOrderNo(order.getOrderNo());
        entity.setCustomerId(order.getCustomerId());
        entity.setCustomerIp(order.getCustomerIp());
        entity.setDevice(order.getDevice());
        entity.setAmount(order.getAmount());
        entity.setCount(order.getCount());
        entity.setCurrency(order.getCurrency());
        entity.setPayStatus(order.getPayStatus().getCode());
        entity.setOrderType(order.getOrderType().getCode());
        entity.setPaidTime(order.getPaidTime());
        entity.setCreateTime(order.getCreateTime());
        entity.setUpdateTime(order.getUpdateTime());
    }

    private static OrderItem toDomainItem(OrderItemEntity entity) {
        return OrderItem.builder()
                .id(entity.getId())
                .orderId(entity.getOrder().getId())
                .sku(entity.getSku())
                .name(entity.getName())
                .quantity(entity.getQuantity())
                .unitPrice(entity.getUnitPrice())
                .build();
    }

    private static OrderItemEntity toEntityItem(OrderEntity orderEntity, OrderItem item) {
        return OrderItemEntity.builder()
                .id(item.getId() <= 0 ? null : item.getId())
                .order(orderEntity)
                .sku(item.getSku())
                .name(item.getName())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .build();
    }
}
