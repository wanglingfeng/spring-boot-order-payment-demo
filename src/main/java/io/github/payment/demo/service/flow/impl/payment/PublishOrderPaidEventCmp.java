package io.github.payment.demo.service.flow.impl.payment;

import io.github.payment.demo.service.context.flow.payment.PaymentCallbackContext;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import io.github.payment.demo.service.event.DomainEventPublisher;
import io.github.payment.demo.service.event.OrderPaidEvent;
import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Publishes an event after a successful payment.
 */
@Component
@RequiredArgsConstructor
public class PublishOrderPaidEventCmp extends AbstractFlowComponent<PaymentCallbackContext> {

    private final DomainEventPublisher eventPublisher;

    /**
     * Publishes only for successful callbacks.
     */
    @Override
    protected void doExecute(PaymentCallbackContext context) {
        PaymentCallbackCommand command = context.getCallbackCommand();
        if (command.status() != PaymentStatus.SUCCESS) {
            return;
        }

        OrderPaidEvent event = OrderPaidEvent.builder()
                .orderNo(context.getOrderNo())
                .providerTransactionId(command.providerTransactionId())
                .occurredAt(Instant.now())
                .build();

        eventPublisher.publish(event);
    }
}
