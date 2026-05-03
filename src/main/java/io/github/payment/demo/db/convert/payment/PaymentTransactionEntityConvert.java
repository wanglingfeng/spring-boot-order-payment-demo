package io.github.payment.demo.db.convert.payment;

import io.github.payment.demo.db.entity.payment.PaymentTransactionEntity;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;

/**
 * Converts payment transaction domain objects and entities.
 */
public class PaymentTransactionEntityConvert {

    private PaymentTransactionEntityConvert() {
    }

    /**
     * Converts a payment transaction entity to a domain object.
     */
    public static PaymentTransaction toDomain(PaymentTransactionEntity entity) {
        if (entity == null) {
            return null;
        }
        return PaymentTransaction.builder()
                .id(entity.getId())
                .orderNo(entity.getOrderNo())
                .provider(PaymentProvider.fromCode(entity.getProvider()))
                .providerTransactionId(entity.getProviderTransactionId())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .status(PaymentStatus.fromCode(entity.getStatus()))
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .version(entity.getVersion())
                .build();
    }

    /**
     * Converts a domain payment transaction to an entity.
     */
    public static PaymentTransactionEntity toEntity(PaymentTransaction transaction) {
        return PaymentTransactionEntity.builder()
                .id(transaction.getId())
                .orderNo(transaction.getOrderNo())
                .provider(transaction.getProvider().getCode())
                .providerTransactionId(transaction.getProviderTransactionId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus().getCode())
                .createdAt(transaction.getCreatedAt())
                .updatedAt(transaction.getUpdatedAt())
                .version(transaction.getVersion())
                .build();
    }
}
