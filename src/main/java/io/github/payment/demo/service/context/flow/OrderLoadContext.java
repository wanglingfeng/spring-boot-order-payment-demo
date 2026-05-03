package io.github.payment.demo.service.context.flow;

import io.github.payment.demo.service.domain.order.Order;

/**
 * Contract for flow contexts that can load an order.
 */
public interface OrderLoadContext {

    Long getOrderId();

    String getOrderNo();

    void setOrderNo(String orderNo);

    void setOrder(Order order);

    Order getOrder();
}
