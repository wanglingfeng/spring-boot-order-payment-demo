package io.github.payment.demo.service.impl;

import io.github.payment.demo.db.entity.idempotency.IdempotencyRecordEntity;
import io.github.payment.demo.db.repository.idempotency.IdempotencyRecordRepository;
import io.github.payment.demo.service.interfaces.IdempotencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

/**
 * Database-backed idempotency service.
 */
@Service
@RequiredArgsConstructor
public class IdempotencyServiceImpl implements IdempotencyService {

    private final IdempotencyRecordRepository repository;

    /**
     * Returns true only for the first successful claim of a key.
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public boolean tryStart(String idempotencyKey) {
        // The table unique key models Redis SETNX;
        // Redis is usually better for high-volume callback idempotency.
        if (repository.findByIdempotencyKey(idempotencyKey).isPresent()) {
            return false;
        }
        try {
            repository.saveAndFlush(IdempotencyRecordEntity.builder()
                    .idempotencyKey(idempotencyKey)
                    .status("DONE")
                    .createdAt(Instant.now())
                    .build());
            return true;
        } catch (DataIntegrityViolationException ex) {
            return false;
        }
    }
}
