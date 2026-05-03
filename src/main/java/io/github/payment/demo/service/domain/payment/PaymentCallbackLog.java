package io.github.payment.demo.service.domain.payment;

import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Audit record for a payment provider callback.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentCallbackLog {

    private Long id;

    private String idempotencyKey;

    private PaymentProvider provider;

    private String providerTransactionId;

    private String orderNo;

    private boolean accepted;

    private String payload;

    private Instant createdAt;
}
