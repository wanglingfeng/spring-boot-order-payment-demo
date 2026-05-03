package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.domain.order.Order;

/**
 * Domain service for order persistence operations.
 */
public interface OrderService {

    /**
     * Gets an order by database id.
     */
    Order getById(long id);

    /**
     * Gets an order by business order number.
     */
    Order getByOrderNo(String orderNo);

    /**
     * Creates an order.
     */
    void create(Order order);

    /**
     * Updates an order.
     */
    void update(Order order);
}
