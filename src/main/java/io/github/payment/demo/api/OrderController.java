package io.github.payment.demo.api;

import io.github.payment.demo.api.dto.CreateOrderRequest;
import io.github.payment.demo.api.dto.OrderResponse;
import io.github.payment.demo.api.dto.PayOrderRequest;
import io.github.payment.demo.api.dto.PaymentCallbackRequest;
import io.github.payment.demo.api.dto.PaymentTransactionResponse;
import io.github.payment.demo.service.model.order.CreateOrderItemCommand;
import io.github.payment.demo.service.interfaces.OrderApplicationService;
import io.github.payment.demo.service.interfaces.PaymentApplicationService;
import io.github.payment.demo.service.domain.payment.PaymentTransaction;
import io.github.payment.demo.service.model.payment.PaymentCallbackCommand;
import io.github.payment.demo.service.model.payment.PaymentCallbackResult;
import io.github.payment.demo.service.domain.order.Order;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Order and payment API used by the demo clients.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderApplicationService orderApplicationService;
    private final PaymentApplicationService paymentApplicationService;

    /**
     * Creates an order and returns its current view.
     */
    @PostMapping("/orders")
    public OrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
        List<CreateOrderItemCommand> items = request.items().stream()
                .map(item -> CreateOrderItemCommand.builder()
                        .sku(item.sku())
                        .name(item.name())
                        .quantity(item.quantity())
                        .unitPrice(item.unitPrice())
                        .build())
                .toList();
        Order order = orderApplicationService.createOrder(request.customerId(), request.currency(), items);
        return OrderResponse.from(order);
    }

    /**
     * Gets an order by business order number.
     */
    @GetMapping("/orders/{orderNo}")
    public OrderResponse getOrder(@PathVariable String orderNo) {
        Order order = orderApplicationService.getOrder(orderNo);
        return OrderResponse.from(order);
    }

    /**
     * Starts payment for an existing order.
     */
    @PostMapping("/orders/{orderNo}/pay")
    public PaymentTransactionResponse startPayment(@PathVariable String orderNo,
                                                   @Valid @RequestBody PayOrderRequest request) {
        PaymentTransaction transaction = paymentApplicationService.startPayment(orderNo, request.provider());
        return PaymentTransactionResponse.from(transaction);
    }

    /**
     * Simulates a payment provider callback.
     */
    @PostMapping("/orders/callback/mock-provider")
    public PaymentCallbackResult mockProviderCallback(@Valid @RequestBody PaymentCallbackRequest request) {
        PaymentCallbackCommand command = PaymentCallbackCommand.builder()
                .provider(request.provider())
                .providerTransactionId(request.providerTransactionId())
                .orderNo(request.orderNo())
                .amount(request.amount())
                .currency(request.currency())
                .status(request.status())
                .signature(request.signature())
                .build();
        return paymentApplicationService.handleCallback(command);
    }
}
