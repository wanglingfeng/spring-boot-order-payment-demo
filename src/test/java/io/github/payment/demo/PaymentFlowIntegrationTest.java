package io.github.payment.demo;

import io.github.payment.demo.db.repository.delivery.DeliveryRecordRepository;
import io.github.payment.demo.db.repository.payment.PaymentCallbackLogRepository;
import io.github.payment.demo.db.repository.payment.PaymentTransactionRepository;
import io.github.payment.demo.service.model.delivery.DeliveryResult;
import io.github.payment.demo.service.interfaces.DeliveryService;
import io.github.payment.demo.service.domain.delivery.enums.DeliveryStatus;
import io.github.payment.demo.service.model.order.CreateOrderItemCommand;
import io.github.payment.demo.service.interfaces.OrderApplicationService;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.domain.payment.enums.PaymentProvider;
import io.github.payment.demo.service.domain.payment.enums.PaymentStatus;
import io.github.payment.demo.service.interfaces.PaymentApplicationService;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;
import io.github.payment.demo.service.domain.order.Order;
import io.github.payment.demo.service.domain.order.enums.PayStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class PaymentFlowIntegrationTest {

    @Autowired
    private OrderApplicationService orderApplicationService;

    @Autowired
    private PaymentApplicationService paymentApplicationService;

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private DeliveryRecordRepository deliveryRecordRepository;

    @Autowired
    private PaymentTransactionRepository paymentTransactionRepository;

    @Autowired
    private PaymentCallbackLogRepository paymentCallbackLogRepository;

    @Test
    void shouldCreateOrderStartPaymentAndDeliverAfterSuccessfulCallback() {
        Order order = createSampleOrder();

        PaymentTransaction transaction = paymentApplicationService.startPayment(order.getOrderNo(), PaymentProvider.MOCK_WALLET);

        PaymentCallbackResult result = paymentApplicationService.handleCallback(successCallback(order, "tx-10001"));

        Order updatedOrder = orderApplicationService.getOrder(order.getOrderNo());
        assertThat(transaction.getStatus()).isEqualTo(PaymentStatus.PENDING);
        assertThat(result.accepted()).isTrue();
        assertThat(updatedOrder.getPayStatus()).isEqualTo(PayStatus.DELIVERED);
        assertThat(paymentTransactionRepository.findAll())
                .singleElement()
                .satisfies(entity -> {
                    assertThat(entity.getProvider()).isEqualTo(PaymentProvider.MOCK_WALLET.getCode());
                    assertThat(entity.getStatus()).isEqualTo(PaymentStatus.SUCCESS.getCode());
                });
        assertThat(paymentCallbackLogRepository.findAll())
                .singleElement()
                .satisfies(entity -> assertThat(entity.getProvider()).isEqualTo(PaymentProvider.MOCK_WALLET.getCode()));
        assertThat(deliveryRecordRepository.findByOrderNo(order.getOrderNo()))
                .isPresent()
                .get()
                .satisfies(entity -> assertThat(entity.getStatus()).isEqualTo(DeliveryStatus.DELIVERED.getCode()));
    }

    @Test
    void shouldIgnoreDuplicatePaymentCallbackAndAvoidDuplicateDelivery() {
        Order order = createSampleOrder();
        paymentApplicationService.startPayment(order.getOrderNo(), PaymentProvider.MOCK_WALLET);

        PaymentCallbackCommand callback = successCallback(order, "tx-duplicate");
        PaymentCallbackResult first = paymentApplicationService.handleCallback(callback);
        PaymentCallbackResult second = paymentApplicationService.handleCallback(callback);
        DeliveryResult retryDelivery = deliveryService.deliver(order.getOrderNo());

        assertThat(first.accepted()).isTrue();
        assertThat(second.accepted()).isFalse();
        assertThat(retryDelivery.status()).isEqualTo(DeliveryStatus.SKIPPED_DUPLICATE);
        assertThat(deliveryRecordRepository.findAll()).hasSize(1);
    }

    private Order createSampleOrder() {
        return orderApplicationService.createOrder(
                "vip-10001",
                "USD",
                List.of(CreateOrderItemCommand.builder()
                        .sku("VIP-PACK-001")
                        .name("VIP Pack")
                        .quantity(1)
                        .unitPrice(1999)
                        .build())
        );
    }

    private PaymentCallbackCommand successCallback(Order order, String transactionId) {
        return PaymentCallbackCommand.builder()
                .provider(PaymentProvider.MOCK_WALLET)
                .providerTransactionId(transactionId)
                .orderNo(order.getOrderNo())
                .amount(order.getAmount())
                .currency(order.getCurrency())
                .status(PaymentStatus.SUCCESS)
                .signature("wallet-signature")
                .build();
    }
}
