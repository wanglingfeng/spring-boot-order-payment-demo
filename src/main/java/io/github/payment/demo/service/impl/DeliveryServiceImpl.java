package io.github.payment.demo.service.impl;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.db.entity.delivery.DeliveryRecordEntity;
import io.github.payment.demo.db.repository.delivery.DeliveryRecordRepository;
import io.github.payment.demo.service.domain.delivery.enums.DeliveryStatus;
import io.github.payment.demo.service.event.OrderPaidEvent;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import io.github.payment.demo.service.factory.delivery.DeliveryFactory;
import io.github.payment.demo.service.interfaces.DeliveryService;
import io.github.payment.demo.service.interfaces.OrderService;
import io.github.payment.demo.service.model.delivery.DeliveryResult;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Default delivery service with duplicate delivery protection.
 */
@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final OrderService orderService;
    private final DeliveryFactory deliveryFactory;
    private final DeliveryRecordRepository deliveryRecordRepository;

    /**
     * Delivers an order when a paid event is published.
     */
    @EventListener
    @Transactional
    public void onOrderPaid(OrderPaidEvent event) {
        deliver(event.orderNo());
    }

    /**
     * Delivers an order by order number.
     */
    @Transactional
    @Override
    public DeliveryResult deliver(String orderNo) {
        Optional<DeliveryRecordEntity> deliveryRecord = deliveryRecordRepository.findByOrderNo(orderNo);
        if (deliveryRecord.isPresent()) {
            return DeliveryResult.builder()
                    .status(DeliveryStatus.SKIPPED_DUPLICATE)
                    .message("Order already delivered")
                    .build();
        }

        Order order = orderService.getByOrderNo(orderNo);
        if (order == null) {
            throw new BusinessException("Order not found: " + orderNo);
        }

        try {
            // Duplicate delivery is finally guarded by the delivery_records.order_no unique key.
            deliveryFactory.deliver(order);
        } catch (DataIntegrityViolationException ex) {
            return DeliveryResult.builder()
                    .status(DeliveryStatus.SKIPPED_DUPLICATE)
                    .message("Duplicate delivery prevented")
                    .build();
        }

        order.setPayStatus(PayStatus.DELIVERED);
        orderService.update(order);
        return DeliveryResult.builder()
                .status(DeliveryStatus.DELIVERED)
                .message("Order delivered")
                .build();
    }
}
