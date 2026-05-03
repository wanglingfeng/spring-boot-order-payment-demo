package io.github.payment.demo.service.domain.order.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Payment and fulfillment status of an order.
 */
@Getter
@RequiredArgsConstructor
public enum PayStatus {
    PAYING(10),
    PAID(20),
    DELIVERED(30),
    FAILED(40);

    private final int code;

    /**
     * Converts the database code to an enum value.
     */
    public static PayStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PayStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        return null;
    }
}
