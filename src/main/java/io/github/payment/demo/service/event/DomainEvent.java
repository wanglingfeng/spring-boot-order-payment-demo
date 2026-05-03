package io.github.payment.demo.service.event;

import java.time.Instant;

/**
 * Base contract for local domain events.
 */
public interface DomainEvent {

    /**
     * Returns a stable event type name.
     */
    String eventType();

    /**
     * Returns the time when the event happened.
     */
    Instant occurredAt();
}
