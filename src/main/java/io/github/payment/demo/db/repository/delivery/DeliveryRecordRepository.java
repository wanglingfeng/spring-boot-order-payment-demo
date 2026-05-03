package io.github.payment.demo.db.repository.delivery;

import io.github.payment.demo.db.entity.delivery.DeliveryRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for delivery records.
 */
public interface DeliveryRecordRepository extends JpaRepository<DeliveryRecordEntity, Long> {

    /**
     * Finds delivery status by order number.
     */
    Optional<DeliveryRecordEntity> findByOrderNo(String orderNo);
}
