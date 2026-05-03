package io.github.payment.demo.service.event;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Domain event publisher backed by Spring local events.
 */
@Component
@RequiredArgsConstructor
public class LocalDomainEventPublisher implements DomainEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(LocalDomainEventPublisher.class);

    private final ApplicationEventPublisher applicationEventPublisher;

    /**
     * Publishes an event inside the current Spring application.
     */
    @Override
    public void publish(DomainEvent event) {
        // Local Spring events keep the demo small;
        // Kafka plus outbox is the usual production replacement.
        log.info("Publishing domain event: {}", event.eventType());
        applicationEventPublisher.publishEvent(event);
    }
}
