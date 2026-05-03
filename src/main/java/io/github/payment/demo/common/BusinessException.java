package io.github.payment.demo.common;

/**
 * Exception used for expected business failures.
 */
public class BusinessException extends RuntimeException {

    /**
     * Creates a business exception with a user-facing message.
     */
    public BusinessException(String message) {
        super(message);
    }
}
