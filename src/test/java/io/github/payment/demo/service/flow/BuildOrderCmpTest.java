package io.github.payment.demo.service.flow;

import io.github.payment.demo.service.context.flow.BuyOrderContext;
import io.github.payment.demo.service.context.flow.CreateOrderItemInfo;
import io.github.payment.demo.service.domain.order.enums.OrderType;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import io.github.payment.demo.service.flow.impl.order.BuildOrderCmp;
import io.github.payment.demo.service.generator.OrderNoGenerator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BuildOrderCmpTest {

    private final BuildOrderCmp buildOrderCmp = new BuildOrderCmp(new OrderNoGenerator());

    @Test
    void shouldBuildOrderDomainFromBuyContext() {
        BuyOrderContext context = BuyOrderContext.builder()
                .customerId("customer-1")
                .customerIp("127.0.0.1")
                .device("ios")
                .currency("USD")
                .itemList(List.of(
                        CreateOrderItemInfo.builder().sku("SKU-1").name("Product A").quantity(2).unitPrice(500).build(),
                        CreateOrderItemInfo.builder().sku("SKU-2").name("Product B").quantity(1).unitPrice(300).build()
                ))
                .build();

        buildOrderCmp.execute(context);

        assertThat(context.getOrderNo()).startsWith("OD");
        assertThat(context.getOrder().getAmount()).isEqualTo(1300);
        assertThat(context.getOrder().getCount()).isEqualTo(3);
        assertThat(context.getOrder().getPayStatus()).isEqualTo(PayStatus.PAYING);
        assertThat(context.getOrder().getOrderType()).isEqualTo(OrderType.NORMAL);
    }
}
