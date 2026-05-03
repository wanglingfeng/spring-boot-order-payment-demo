package io.github.payment.demo.service.domain.order;

import io.github.payment.demo.service.domain.order.enums.OrderType;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Order aggregate used by the service layer.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    private long id;

    private String orderNo;

    private String customerId;

    @Builder.Default
    private String customerIp = "";

    @Builder.Default
    private String device = "";

    private long amount;

    private int count;

    private String currency;

    private PayStatus payStatus;

    private OrderType orderType;

    private LocalDateTime paidTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @Builder.Default
    private List<OrderItem> itemList = new ArrayList<>();
}
