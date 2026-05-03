package io.github.payment.demo.db.convert.delivery;

import io.github.payment.demo.db.entity.delivery.DeliveryRecordEntity;
import io.github.payment.demo.service.domain.delivery.DeliveryRecord;

/**
 * Converts delivery domain records to persistence entities.
 */
public class DeliveryRecordEntityConvert {

    private DeliveryRecordEntityConvert() {
    }

    /**
     * Converts a delivery record to an entity.
     */
    public static DeliveryRecordEntity toEntity(DeliveryRecord deliveryRecord) {
        return DeliveryRecordEntity.builder()
                .id(deliveryRecord.getId())
                .orderNo(deliveryRecord.getOrderNo())
                .entitlementCode(deliveryRecord.getEntitlementCode())
                .status(deliveryRecord.getStatus().getCode())
                .createdAt(deliveryRecord.getCreatedAt())
                .build();
    }
}
