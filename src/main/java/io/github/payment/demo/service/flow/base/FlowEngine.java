package io.github.payment.demo.service.flow.base;

import io.github.payment.demo.common.BusinessException;
import io.github.payment.demo.service.flow.base.component.FlowComponent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Executes a flow selected by the context flow code.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FlowEngine {

    private final FlowFactory flowFactory;

    /**
     * Executes all components in the selected flow.
     */
    public void execute(BaseFlowContext context) {
        Flow flow = flowFactory.getFlowByCode(context.getCode());
        if (flow == null) {
            throw new BusinessException("Flow not found: " + context.getCode());
        }

        if (flow.getComponentList().isEmpty()) {
            throw new BusinessException("Flow component list is empty: " + context.getCode());
        }

        long startTime = System.currentTimeMillis();
        for (FlowComponent component : flow.getComponentList()) {
            if (context.isJumpOut()) {
                log.info("Skip remaining flow components, flow={}, component={}",
                        context.getCode(), component.getClass().getSimpleName());
                break;
            }
            component.execute(context);
        }
        log.info("Flow executed, flow={}, cost={}ms", context.getCode(), System.currentTimeMillis() - startTime);
    }
}
