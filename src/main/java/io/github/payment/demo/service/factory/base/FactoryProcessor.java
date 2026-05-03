package io.github.payment.demo.service.factory.base;

/**
 * Processor that can be selected by a factory key.
 */
public interface FactoryProcessor<K, P> {

    /**
     * Returns the key used to route to this processor.
     */
    K key();

    /**
     * Handles the routed parameter.
     */
    void process(P param);
}
