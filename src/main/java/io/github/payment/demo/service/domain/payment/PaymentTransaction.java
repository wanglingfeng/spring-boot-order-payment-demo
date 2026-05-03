package io.github.payment.demo.service.domain.payment;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Payment transaction domain object.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentTransaction {

    private Long id;

    private String orderNo;

    private PaymentProvider provider;

    private String providerTransactionId;

    private long amount;

    private String currency;

    private PaymentStatus status;

    private Instant createdAt;

    private Instant updatedAt;

    private Long version;

    /**
     * Marks the transaction as successful.
     */
    public void markSuccess(String providerTransactionId) {
        if (status == PaymentStatus.SUCCESS) {
            return;
        }
        this.providerTransactionId = providerTransactionId;
        this.status = PaymentStatus.SUCCESS;
        this.updatedAt = Instant.now();
    }

    /**
     * Marks the transaction as failed.
     */
    public void markFailed(String providerTransactionId) {
        this.providerTransactionId = providerTransactionId;
        this.status = PaymentStatus.FAILED;
        this.updatedAt = Instant.now();
    }
}
