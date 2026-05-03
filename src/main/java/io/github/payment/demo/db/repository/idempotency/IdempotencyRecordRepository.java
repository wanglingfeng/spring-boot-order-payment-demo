package io.github.payment.demo.db.repository.idempotency;

import io.github.payment.demo.db.entity.idempotency.IdempotencyRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for idempotency records.
 */
public interface IdempotencyRecordRepository extends JpaRepository<IdempotencyRecordEntity, Long> {

    /**
     * Finds an idempotency record by key.
     */
    Optional<IdempotencyRecordEntity> findByIdempotencyKey(String idempotencyKey);
}
