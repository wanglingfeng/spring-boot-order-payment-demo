package io.github.payment.demo.db.repository.payment;

import io.github.payment.demo.db.entity.payment.PaymentCallbackLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for payment callback audit logs.
 */
public interface PaymentCallbackLogRepository extends JpaRepository<PaymentCallbackLogEntity, Long> {
}
