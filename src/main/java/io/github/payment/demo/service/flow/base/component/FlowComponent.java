package io.github.payment.demo.service.flow.base.component;

import io.github.payment.demo.service.flow.base.BaseFlowContext;

/**
 * Executable step in a flow.
 */
public interface FlowComponent {

    /**
     * Executes the component against a flow context.
     */
    <T extends BaseFlowContext> void execute(T context);
}
