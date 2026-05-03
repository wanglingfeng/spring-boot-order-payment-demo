package io.github.payment.demo.service.factory.delivery;

import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.enums.OrderType;
import io.github.payment.demo.service.factory.base.BaseFactory;
import io.github.payment.demo.service.factory.base.FactoryProcessor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Routes fulfillment to a processor by order type.
 */
@Component
public class DeliveryFactory extends BaseFactory<OrderType, Order> {

    /**
     * Builds the factory from all delivery processors.
     */
    public DeliveryFactory(List<DeliveryProcessor> processorList) {
        super(processorList);
    }

    /**
     * Delivers the given order through its order type processor.
     */
    public void deliver(Order order) {
        execute(order.getOrderType(), order);
    }

    /**
     * Processor type used by this factory.
     */
    public interface DeliveryProcessor extends FactoryProcessor<OrderType, Order> {
    }
}
