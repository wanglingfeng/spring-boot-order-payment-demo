package io.github.payment.demo.service.domain.delivery;

import io.github.payment.demo.service.domain.delivery.enums.DeliveryStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Delivery domain record for granted entitlement.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryRecord {

    private Long id;

    private String orderNo;

    private String entitlementCode;

    private DeliveryStatus status;

    private Instant createdAt;
}
