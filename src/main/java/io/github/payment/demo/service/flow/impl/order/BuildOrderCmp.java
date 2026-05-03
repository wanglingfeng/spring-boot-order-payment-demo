package io.github.payment.demo.service.flow.impl.order;

import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.context.flow.BaseOrderContext;
import io.github.payment.demo.service.context.flow.CreateOrderItemInfo;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.OrderItem;
import io.github.payment.demo.service.domain.order.enums.OrderType;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import io.github.payment.demo.service.generator.OrderNoGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Builds an order domain object from order creation context.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class BuildOrderCmp extends AbstractFlowComponent<BaseOrderContext> {

    private final OrderNoGenerator orderNoGenerator;

    /**
     * Creates the order, totals, and order items.
     */
    @Override
    protected void doExecute(BaseOrderContext context) {
        String orderNo = orderNoGenerator.next();
        List<OrderItem> orderItemList = context.getItemList().stream()
                .map(this::buildOrderItem)
                .toList();
        long amount = orderItemList.stream()
                .mapToLong(item -> item.getQuantity() * item.getUnitPrice())
                .sum();
        int count = orderItemList.stream()
                .mapToInt(OrderItem::getQuantity)
                .sum();

        Order order = Order.builder()
                .orderNo(orderNo)
                .customerId(context.getCustomerId())
                .customerIp(context.getCustomerIp())
                .device(context.getDevice())
                .amount(amount)
                .count(count)
                .currency(context.getCurrency())
                .payStatus(PayStatus.PAYING)
                .orderType(OrderType.NORMAL)
                .paidTime(LocalDateTime.of(1970, 1, 1, 0, 0))
                .createTime(LocalDateTime.now())
                .itemList(orderItemList)
                .build();

        context.setOrderNo(orderNo);
        context.setOrder(order);
    }

    /**
     * Converts item input to a domain item.
     */
    private OrderItem buildOrderItem(CreateOrderItemInfo item) {
        return OrderItem.builder()
                .sku(item.getSku())
                .name(item.getName())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .build();
    }
}
