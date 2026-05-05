package io.github.payment.demo.service.flow.impl.order;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.context.flow.OrderPersistContext;
import io.github.payment.demo.service.flow.base.BaseFlowContext;
import io.github.payment.demo.service.flow.base.component.AbstractFlowComponent;
import io.github.payment.demo.service.interfaces.OrderService;
import io.github.payment.demo.service.model.order.OrderPersistType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Persists the order in a flow context.
 */
@Component
@RequiredArgsConstructor
public class SaveOrderCmp extends AbstractFlowComponent<BaseFlowContext> {

    private final OrderService orderService;

    /**
     * Creates or updates an order according to the context persist type.
     */
    @Override
    protected void doExecute(BaseFlowContext context) {
        if (!(context instanceof OrderPersistContext persistContext)) {
            throw new BusinessException("Flow context does not support order persistence");
        }

        OrderPersistType orderPersistType = persistContext.getOrderPersistType();
        if (orderPersistType == null) {
            return;
        }

        if (orderPersistType == OrderPersistType.CREATE) {
            orderService.create(persistContext.getOrder());
            return;
        }

        orderService.update(persistContext.getOrder());
    }
}
