package io.github.payment.demo.service.impl;

import io.github.payment.demo.service.context.flow.payment.PaymentCallbackContext;
import io.github.payment.demo.service.context.flow.payment.StartPaymentContext;
import io.github.payment.demo.service.flow.base.BaseFlowContext;
import io.github.payment.demo.service.flow.base.FlowEngine;
import io.github.payment.demo.service.interfaces.PaymentTradeService;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Default payment trade service that wraps flow execution with locks.
 */
@Service
@RequiredArgsConstructor
public class PaymentTradeServiceImpl implements PaymentTradeService {

    private final FlowEngine flowEngine;
    private final Map<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    /**
     * Executes the start payment flow.
     */
    @Override
    public void startPayment(StartPaymentContext context) {
        String lockKey = "payment:start:" + context.getOrderId();
        lockExecute(lockKey, context);
    }

    /**
     * Executes the callback flow.
     */
    @Override
    public void handleCallback(PaymentCallbackContext context) {
        PaymentCallbackCommand command = context.getCallbackCommand();
        String lockKey = "payment:callback:" + command.provider() + ":" + command.providerTransactionId();
        lockExecute(lockKey, context);
    }

    /**
     * Executes a payment flow under a local lock.
     */
    private void lockExecute(String lockKey, BaseFlowContext context) {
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
