package io.github.payment.demo.api;

import io.github.payment.demo.service.model.delivery.DeliveryResult;
import io.github.payment.demo.service.interfaces.AdminOrderApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Admin API for operational order actions.
 */
@RestController
@RequestMapping("/api/admin/orders")
@RequiredArgsConstructor
public class AdminOrderController {

    private final AdminOrderApplicationService adminOrderApplicationService;

    /**
     * Retries delivery for a paid order.
     */
    @PostMapping("/{orderId}/retry-delivery")
    public DeliveryResult retryDelivery(@PathVariable Long orderId) {
        return adminOrderApplicationService.retryDelivery(orderId);
    }
}
