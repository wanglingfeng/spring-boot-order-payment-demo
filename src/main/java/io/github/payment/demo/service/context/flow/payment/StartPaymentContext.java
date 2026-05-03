package io.github.payment.demo.service.context.flow.payment;

import io.github.payment.demo.config.FlowConfig;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

/**
 * Flow context for starting payment.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
public class StartPaymentContext extends BasePaymentContext {

    private PaymentProvider provider;

    /**
     * Returns the flow code for starting payment.
     */
    @Override
    public String getCode() {
        return FlowConfig.START_PAYMENT_FLOW;
    }
}
