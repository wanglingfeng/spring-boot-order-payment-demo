package io.github.payment.demo.service.interfaces;

import io.github.payment.demo.service.context.flow.BuyOrderContext;

/**
 * Trade service for order flow execution.
 */
public interface OrderTradeService {

    /**
     * Executes the buy order flow.
     */
    void buy(BuyOrderContext context);
}
