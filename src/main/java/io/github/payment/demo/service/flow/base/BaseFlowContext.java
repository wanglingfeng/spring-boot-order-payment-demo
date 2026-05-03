package io.github.payment.demo.service.flow.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Base context shared by all flow executions.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseFlowContext {

    private String requestId;

    private boolean jumpOut;

    /**
     * Returns the flow code used to select a flow.
     */
    public abstract String getCode();
}
