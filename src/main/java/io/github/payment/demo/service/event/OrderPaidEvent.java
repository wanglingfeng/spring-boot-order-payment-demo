package io.github.payment.demo.service.event;

import io.github.payment.demo.service.event.DomainEvent;
import lombok.Builder;

import java.time.Instant;

/**
 * Event emitted after an order is marked as paid.
 */
@Builder
public record OrderPaidEvent(String orderNo, String providerTransactionId, Instant occurredAt) implements DomainEvent {

    /**
     * Returns the event type for order paid events.
     */
    @Override
    public String eventType() {
        return "ORDER_PAID";
    }
}
