package io.github.payment.demo.service.event;

/**
 * Publishes domain events.
 */
public interface DomainEventPublisher {

    /**
     * Publishes one event.
     */
    void publish(DomainEvent event);
}
