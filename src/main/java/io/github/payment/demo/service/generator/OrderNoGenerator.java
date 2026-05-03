package io.github.payment.demo.service.generator;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates readable demo order numbers.
 */
@Component
public class OrderNoGenerator {

    /**
     * Returns the next order number.
     */
    public String next() {
        long epochMillis = Instant.now().toEpochMilli();
        int suffix = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "OD" + epochMillis + suffix;
    }
}
