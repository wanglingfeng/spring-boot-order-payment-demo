package io.github.payment.demo.service.context.flow.payment;

import io.github.payment.demo.config.FlowConfig;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

/**
 * Flow context for handling payment callbacks.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
public class PaymentCallbackContext extends BasePaymentContext {

    private PaymentCallbackCommand callbackCommand;

    private boolean firstCallback;

    private PaymentCallbackResult result;

    /**
     * Returns the flow code for payment callback handling.
     */
    @Override
    public String getCode() {
        return FlowConfig.PAYMENT_CALLBACK_FLOW;
    }
}
