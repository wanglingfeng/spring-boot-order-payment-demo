package io.github.payment.demo.service.factory.delivery;

import io.github.payment.demo.db.convert.delivery.DeliveryRecordEntityConvert;
import io.github.payment.demo.db.entity.delivery.DeliveryRecordEntity;
import io.github.payment.demo.db.repository.delivery.DeliveryRecordRepository;
import io.github.payment.demo.service.domain.delivery.DeliveryRecord;
import io.github.payment.demo.service.domain.delivery.enums.DeliveryStatus;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.enums.OrderType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Delivery processor for normal orders.
 */
@Component
@RequiredArgsConstructor
public class NormalOrderDeliveryProcessor implements DeliveryFactory.DeliveryProcessor {

    private final DeliveryRecordRepository deliveryRecordRepository;

    /**
     * Routes normal orders to this processor.
     */
    @Override
    public OrderType key() {
        return OrderType.NORMAL;
    }

    /**
     * Grants the demo entitlement for a normal order.
     */
    @Override
    public void process(Order order) {
        DeliveryRecord deliveryRecord = DeliveryRecord.builder()
                .orderNo(order.getOrderNo())
                .entitlementCode("ENTITLEMENT-" + order.getOrderNo())
                .status(DeliveryStatus.DELIVERED)
                .createdAt(Instant.now())
                .build();

        DeliveryRecordEntity entity = DeliveryRecordEntityConvert.toEntity(deliveryRecord);
        deliveryRecordRepository.saveAndFlush(entity);
    }
}
