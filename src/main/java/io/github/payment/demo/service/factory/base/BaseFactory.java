package io.github.payment.demo.service.factory.base;

import io.github.payment.demo.common.BusinessException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Small keyed factory base for routing to Spring-collected processors.
 */
public abstract class BaseFactory<K, P> {

    private final Map<K, FactoryProcessor<K, P>> processorMap = new HashMap<>();

    protected BaseFactory(List<? extends FactoryProcessor<K, P>> processorList) {
        // Mirrors the production pattern: Spring collects processors, the factory routes by business key.
        processorList.forEach(processor -> {
            FactoryProcessor<K, P> previous = processorMap.put(processor.key(), processor);
            if (previous != null) {
                throw new BusinessException("Duplicate factory processor: " + processor.key());
            }
        });
    }

    /**
     * Executes the processor registered for the given key.
     */
    protected void execute(K key, P param) {
        FactoryProcessor<K, P> processor = processorMap.get(key);
        if (processor == null) {
            throw new BusinessException("Factory processor not found: " + key);
        }
        processor.process(param);
    }
}
