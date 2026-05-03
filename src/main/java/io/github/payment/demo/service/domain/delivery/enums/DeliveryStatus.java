package io.github.payment.demo.service.domain.delivery.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Result status for delivery attempts.
 */
@Getter
@RequiredArgsConstructor
public enum DeliveryStatus {
    DELIVERED(10),
    SKIPPED_DUPLICATE(20);

    private final int code;

    /**
     * Converts the database code to an enum value.
     */
    public static DeliveryStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (DeliveryStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        return null;
    }
}
