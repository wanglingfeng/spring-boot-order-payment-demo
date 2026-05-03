package io.github.payment.demo.service.impl;

import io.github.payment.demo.service.flow.base.FlowEngine;
import io.github.payment.demo.service.context.flow.BuyOrderContext;
import io.github.payment.demo.service.interfaces.OrderTradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Default order trade service that wraps flow execution with a lock.
 */
@Service
@RequiredArgsConstructor
public class OrderTradeServiceImpl implements OrderTradeService {

    private final FlowEngine flowEngine;
    private final Map<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    /**
     * Executes the buy flow for a customer.
     */
    @Override
    public void buy(BuyOrderContext context) {
        String lockKey = "order:buy:" + context.getCustomerId();
        lockExecute(lockKey, context);
    }

    /**
     * Executes a flow under a local lock.
     */
    private void lockExecute(String lockKey, BuyOrderContext context) {
        // Demo uses JVM locks; production should replace this with Redis or database distributed locks.
        ReentrantLock lock = lockMap.computeIfAbsent(lockKey, key -> new ReentrantLock());
        lock.lock();
        try {
            flowEngine.execute(context);
        } finally {
            lock.unlock();
        }
    }
}
