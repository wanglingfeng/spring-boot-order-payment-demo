package io.github.payment.demo.service.context.flow.payment;

import io.github.payment.demo.service.flow.base.BaseFlowContext;
import io.github.payment.demo.service.context.flow.OrderLoadContext;
import io.github.payment.demo.service.context.flow.OrderPersistContext;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.model.order.OrderPersistType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Base context for payment flows that also need order data.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public abstract class BasePaymentContext extends BaseFlowContext implements OrderLoadContext, OrderPersistContext {

    private Long orderId;

    private String orderNo;

    private Order order;

    private PaymentTransaction transaction;

    private OrderPersistType orderPersistType;
}
