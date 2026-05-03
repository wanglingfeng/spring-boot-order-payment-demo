package io.github.payment.demo.service.domain.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Supported mock payment providers.
 */
@Getter
@RequiredArgsConstructor
public enum PaymentProvider {
    MOCK_WALLET(10),
    MOCK_GOOGLE_PAY(20),
    MOCK_APPLE_PAY(30);

    private final int code;

    /**
     * Converts the database code to an enum value.
     */
    public static PaymentProvider fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PaymentProvider provider : values()) {
            if (provider.code == code) {
                return provider;
            }
        }
        return null;
    }
}
