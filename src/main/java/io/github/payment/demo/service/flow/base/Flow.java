package io.github.payment.demo.service.flow.base;

import io.github.payment.demo.service.flow.base.component.FlowComponent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Ordered component list for one business flow.
 */
@Getter
@RequiredArgsConstructor(staticName = "instance")
public class Flow {

    private final String code;

    private final List<FlowComponent> componentList = new ArrayList<>();

    /**
     * Appends one component to the flow.
     */
    public Flow component(FlowComponent flowComponent) {
        componentList.add(flowComponent);
        return this;
    }

    /**
     * Appends one component only when the condition is true.
     */
    public Flow componentWhen(boolean condition, FlowComponent flowComponent) {
        if (condition) {
            component(flowComponent);
        }
        return this;
    }
}
