package io.github.payment.demo.service.impl;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.context.flow.BuyOrderContext;
import io.github.payment.demo.service.context.flow.CreateOrderItemInfo;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.interfaces.OrderApplicationService;
import io.github.payment.demo.service.interfaces.OrderService;
import io.github.payment.demo.service.interfaces.OrderTradeService;
import io.github.payment.demo.service.model.order.CreateOrderItemCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default order application service.
 */
@Service
@RequiredArgsConstructor
public class OrderApplicationServiceImpl implements OrderApplicationService {

    private final OrderTradeService orderTradeService;
    private final OrderService orderService;

    /**
     * Validates input and delegates order creation to the order flow.
     */
    @Transactional
    @Override
    public Order createOrder(String customerId, String currency, List<CreateOrderItemCommand> items) {
        if (items == null || items.isEmpty()) {
            throw new BusinessException("Order must contain at least one item");
        }

        BuyOrderContext context = BuyOrderContext.builder()
                .customerId(customerId)
                .customerIp("127.0.0.1")
                .device("demo-device")
                .currency(currency)
                .itemList(items.stream()
                        .map(item -> CreateOrderItemInfo.builder()
                                .sku(item.sku())
                                .name(item.name())
                                .quantity(item.quantity())
                                .unitPrice(item.unitPrice())
                                .build())
                        .toList())
                .build();
        orderTradeService.buy(context);
        return context.getOrder();
    }

    /**
     * Gets an order or raises a business error.
     */
    @Transactional(readOnly = true)
    @Override
    public Order getOrder(String orderNo) {
        Order order = orderService.getByOrderNo(orderNo);
        if (order == null) {
            throw new BusinessException("Order not found: " + orderNo);
        }
        return order;
    }
}
