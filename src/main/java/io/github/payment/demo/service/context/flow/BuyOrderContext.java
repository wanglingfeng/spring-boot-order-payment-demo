package io.github.payment.demo.service.context.flow;

import io.github.payment.demo.config.FlowConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

/**
 * Flow context for order creation.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
public class BuyOrderContext extends BaseOrderContext {

    /**
     * Returns the flow code for order creation.
     */
    @Override
    public String getCode() {
        return FlowConfig.BUY_ORDER_FLOW;
    }
}
