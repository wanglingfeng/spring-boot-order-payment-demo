package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.model.delivery.DeliveryResult;

/**
 * Service for order fulfillment.
 */
public interface DeliveryService {

    /**
     * Delivers an order by order number.
     */
    DeliveryResult deliver(String orderNo);
}
