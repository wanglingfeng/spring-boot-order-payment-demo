package io.github.payment.demo.api.dto;

import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import lombok.Builder;

import java.time.Instant;

/**
 * API view of a payment transaction.
 */
@Builder
public record PaymentTransactionResponse(
        Long id,
        String orderNo,
        PaymentProvider provider,
        String providerTransactionId,
        long amount,
        String currency,
        PaymentStatus status,
        Instant createdAt
) {

    /**
     * Builds an API response from a domain payment transaction.
     */
    public static PaymentTransactionResponse from(PaymentTransaction transaction) {
        return PaymentTransactionResponse.builder()
                .id(transaction.getId())
                .orderNo(transaction.getOrderNo())
                .provider(transaction.getProvider())
                .providerTransactionId(transaction.getProviderTransactionId())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
