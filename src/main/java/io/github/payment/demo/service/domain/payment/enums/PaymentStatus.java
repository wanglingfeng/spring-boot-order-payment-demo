package io.github.payment.demo.service.domain.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Status of a payment transaction.
 */
@Getter
@RequiredArgsConstructor
public enum PaymentStatus {
    INIT(0),
    PENDING(10),
    SUCCESS(20),
    FAILED(30),
    REFUNDED(40);

    private final int code;

    /**
     * Converts the database code to an enum value.
     */
    public static PaymentStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PaymentStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        return null;
    }
}
