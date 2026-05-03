package io.github.payment.demo.service.domain.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Item contained in an order.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    private long id;

    private long orderId;

    private String sku;

    private String name;

    private int quantity;

    private long unitPrice;
}
