package io.github.payment.demo.service.flow.base;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Registry for all flow definitions.
 */
@Component
public class FlowFactory {

    private final Map<String, Flow> flowMap = new ConcurrentHashMap<>();

    /**
     * Registers all Spring-defined flows by code.
     */
    public FlowFactory(List<Flow> flowList) {
        flowList.forEach(flow -> flowMap.put(flow.getCode(), flow));
    }

    /**
     * Gets a flow by code.
     */
    public Flow getFlowByCode(String code) {
        return flowMap.get(code);
    }
}
