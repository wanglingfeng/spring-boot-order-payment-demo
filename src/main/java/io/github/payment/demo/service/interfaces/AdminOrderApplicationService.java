package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.model.delivery.DeliveryResult;

/**
 * Application service for admin order operations.
 */
public interface AdminOrderApplicationService {

    /**
     * Retries delivery for an order.
     */
    DeliveryResult retryDelivery(String orderNo);
}
