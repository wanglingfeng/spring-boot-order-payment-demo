package io.github.payment.demo.service.flow.base.component;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.flow.base.BaseFlowContext;

/**
 * Base component that centralizes null checks and context casting.
 */
public abstract class AbstractFlowComponent<T extends BaseFlowContext> implements FlowComponent {

    /**
     * Executes the component after validating the context.
     */
    @Override
    @SuppressWarnings("unchecked")
    public <C extends BaseFlowContext> void execute(C context) {
        if (context == null) {
            throw new BusinessException("Flow context must not be null");
        }
        doExecute((T) context);
    }

    /**
     * Implements the component business logic.
     */
    protected abstract void doExecute(T context);
}
