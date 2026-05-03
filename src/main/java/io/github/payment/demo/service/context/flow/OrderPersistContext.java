package io.github.payment.demo.service.context.flow;

import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.model.order.OrderPersistType;

/**
 * Contract for flow contexts that can persist an order.
 */
public interface OrderPersistContext {

    Order getOrder();

    OrderPersistType getOrderPersistType();
}
