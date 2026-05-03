package io.github.payment.demo.service.context.flow;

import io.github.payment.demo.service.flow.base.BaseFlowContext;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.model.order.OrderPersistType;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Base context for flows that build or persist orders.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
public abstract class BaseOrderContext extends BaseFlowContext implements OrderPersistContext {

    private String customerId;

    private String customerIp;

    private String device;

    private String currency;

    private List<CreateOrderItemInfo> itemList;

    private String orderNo;

    private Order order;

    @Builder.Default
    private OrderPersistType orderPersistType = OrderPersistType.CREATE;
}
