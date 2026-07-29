package com.hetsolanki.pulseprobe.limiter;

import com.hetsolanki.pulseprobe.config.AppProperties;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterServiceImpl implements RateLimiterService {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    private final Bandwidth bandwidth;

    public RateLimiterServiceImpl(AppProperties properties) {

        this.bandwidth = Bandwidth.classic(
                properties.getRateLimit().getCapacity(),
                Refill.intervally(
                        properties.getRateLimit().getRefillTokens(),
                        Duration.ofMinutes(
                                properties.getRateLimit().getRefillDurationMinutes()
                        )
                )
        );

    }

    @Override
    public boolean tryConsume(String clientId) {

        Bucket bucket = buckets.computeIfAbsent(
                clientId,
                key -> Bucket.builder()
                        .addLimit(bandwidth)
                        .build()
        );

        return bucket.tryConsume(1);

    }

}