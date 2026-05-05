package io.github.payment.demo.service.flow.impl.order;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.context.flow.OrderLoadContext;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.flow.base.BaseFlowContext;
import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.interfaces.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Loads an order into a flow context.
 */
@Component
@RequiredArgsConstructor
public class LoadOrderCmp extends AbstractFlowComponent<BaseFlowContext> {

    private final OrderService orderService;

    /**
     * Loads the order by id or order number.
     */
    @Override
    protected void doExecute(BaseFlowContext context) {
        if (!(context instanceof OrderLoadContext loadContext)) {
            throw new BusinessException("Flow context does not support order loading");
        }

        Order order = loadOrder(loadContext);
        if (order == null) {
            throw new BusinessException("Order not found");
        }

        loadContext.setOrder(order);
        loadContext.setOrderNo(order.getOrderNo());
    }

    /**
     * Finds the order using the available context identifier.
     */
    private Order loadOrder(OrderLoadContext context) {
        if (context.getOrderId() != null) {
            return orderService.getById(context.getOrderId());
        }

        if (context.getOrderNo() != null && !context.getOrderNo().isBlank()) {
            return orderService.getByOrderNo(context.getOrderNo());
        }

        throw new BusinessException("Order id or order no is required");
    }
}
