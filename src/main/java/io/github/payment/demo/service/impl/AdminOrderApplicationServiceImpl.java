package io.github.payment.demo.service.impl;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.interfaces.AdminOrderApplicationService;
import io.github.payment.demo.service.interfaces.DeliveryService;
import io.github.payment.demo.service.interfaces.OrderService;
import io.github.payment.demo.service.model.delivery.DeliveryResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default admin order application service.
 */
@Service
@RequiredArgsConstructor
public class AdminOrderApplicationServiceImpl implements AdminOrderApplicationService {

    private final OrderService orderService;
    private final DeliveryService deliveryService;

    /**
     * Retries delivery after checking the order exists.
     */
    @Transactional
    @Override
    public DeliveryResult retryDelivery(String orderNo) {
        Order order = orderService.getByOrderNo(orderNo);
        if (order == null) {
            throw new BusinessException("Order not found: " + orderNo);
        }
        return deliveryService.deliver(order.getOrderNo());
    }
}
