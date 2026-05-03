package io.github.payment.demo.service.interfaces;

/**
 * Service for guarding idempotent operations.
 */
public interface IdempotencyService {

    /**
     * Attempts to start processing for an idempotency key.
     */
    boolean tryStart(String idempotencyKey);
}
