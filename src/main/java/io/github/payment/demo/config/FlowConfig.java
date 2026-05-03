package io.github.payment.demo.config;

import io.github.payment.demo.service.flow.base.Flow;
import io.github.payment.demo.service.flow.impl.payment.CreatePaymentTransactionCmp;
import io.github.payment.demo.service.flow.impl.payment.HandlePaymentCallbackCmp;
import io.github.payment.demo.service.flow.impl.payment.PublishOrderPaidEventCmp;
import io.github.payment.demo.service.flow.impl.order.BuildOrderCmp;
import io.github.payment.demo.service.flow.impl.order.LoadOrderCmp;
import io.github.payment.demo.service.flow.impl.order.SaveOrderCmp;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Declares the demo business flows and their component order.
 */
@Configuration
public class FlowConfig {

    public static final String START_PAYMENT_FLOW = "start_payment_flow";
    public static final String PAYMENT_CALLBACK_FLOW = "payment_callback_flow";
    public static final String BUY_ORDER_FLOW = "buy_order_flow";

    @Value("${flow.payment.publish-order-paid-event:true}")
    private boolean publishOrderPaidEvent;

    /**
     * Flow for creating a new order.
     */
    @Bean
    public Flow buyOrderFlow(BuildOrderCmp buildOrderCmp,
                             SaveOrderCmp saveOrderCmp) {
        return Flow.instance(BUY_ORDER_FLOW)
                .component(buildOrderCmp)
                .component(saveOrderCmp);
    }

    /**
     * Flow for creating a payment transaction before provider payment.
     */
    @Bean
    public Flow startPaymentFlow(LoadOrderCmp loadOrderCmp,
                                 CreatePaymentTransactionCmp createPaymentTransactionCmp) {
        return Flow.instance(START_PAYMENT_FLOW)
                .component(loadOrderCmp)
                .component(createPaymentTransactionCmp);
    }

    /**
     * Flow for applying a payment callback.
     */
    @Bean
    public Flow paymentCallbackFlow(LoadOrderCmp loadOrderCmp,
                                    HandlePaymentCallbackCmp handlePaymentCallbackCmp,
                                    SaveOrderCmp saveOrderCmp,
                                    PublishOrderPaidEventCmp publishOrderPaidEventCmp) {
        return Flow.instance(PAYMENT_CALLBACK_FLOW)
                .component(loadOrderCmp)
                .component(handlePaymentCallbackCmp)
                .component(saveOrderCmp)
                .componentWhen(publishOrderPaidEvent, publishOrderPaidEventCmp);
    }
}
