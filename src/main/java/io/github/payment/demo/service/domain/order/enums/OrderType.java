package io.github.payment.demo.service.domain.order.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Business type of an order.
 */
@Getter
@RequiredArgsConstructor
public enum OrderType {
    NORMAL(1);

    private final int code;

    /**
     * Converts the database code to an enum value.
     */
    public static OrderType fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (OrderType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        return null;
    }
}
