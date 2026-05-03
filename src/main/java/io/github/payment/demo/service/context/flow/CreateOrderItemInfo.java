package io.github.payment.demo.service.context.flow;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Item input used inside the order creation flow.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderItemInfo {

    private String sku;

    private String name;

    private int quantity;

    private long unitPrice;
}
