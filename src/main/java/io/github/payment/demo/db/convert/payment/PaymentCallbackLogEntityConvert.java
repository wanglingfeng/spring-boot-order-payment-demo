package io.github.payment.demo.db.convert.payment;

import io.github.payment.demo.db.entity.payment.PaymentCallbackLogEntity;
import io.github.payment.demo.service.domain.payment.PaymentCallbackLog;

/**
 * Converts payment callback logs to persistence entities.
 */
public class PaymentCallbackLogEntityConvert {

    private PaymentCallbackLogEntityConvert() {
    }

    /**
     * Converts a domain callback log to an entity.
     */
    public static PaymentCallbackLogEntity toEntity(PaymentCallbackLog log) {
        return PaymentCallbackLogEntity.builder()
                .id(log.getId())
                .idempotencyKey(log.getIdempotencyKey())
                .provider(log.getProvider().getCode())
                .providerTransactionId(log.getProviderTransactionId())
                .orderNo(log.getOrderNo())
                .accepted(log.isAccepted())
                .payload(log.getPayload())
                .createdAt(log.getCreatedAt())
                .build();
    }
}
