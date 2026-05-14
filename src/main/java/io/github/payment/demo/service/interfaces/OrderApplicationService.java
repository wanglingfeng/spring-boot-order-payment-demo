package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.model.order.CreateOrderItemCommand;

import java.util.List;

/**
 * Application service for order-facing use cases.
 */
public interface OrderApplicationService {

    /**
     * Creates an order.
     */
    Order createOrder(String customerId, String currency, List<CreateOrderItemCommand> items);

    /**
     * Gets an order by business order number.
     */
    Order getOrder(String orderNo);
}
