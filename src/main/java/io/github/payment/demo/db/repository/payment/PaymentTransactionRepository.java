package io.github.payment.demo.db.repository.payment;

import io.github.payment.demo.db.entity.payment.PaymentTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for payment transaction persistence.
 */
public interface PaymentTransactionRepository extends JpaRepository<PaymentTransactionEntity, Long> {

    /**
     * Finds the latest transaction for an order.
     */
    Optional<PaymentTransactionEntity> findFirstByOrderNoOrderByIdDesc(String orderNo);
}
