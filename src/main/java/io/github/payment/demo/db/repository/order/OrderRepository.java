package io.github.payment.demo.db.repository.order;

import io.github.payment.demo.db.entity.order.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for order persistence.
 */
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    /**
     * Finds an order by business order number.
     */
    Optional<OrderEntity> findByOrderNo(String orderNo);
}
