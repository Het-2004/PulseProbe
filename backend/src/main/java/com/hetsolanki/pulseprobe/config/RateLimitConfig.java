package com.hetsolanki.pulseprobe.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RateLimitConfig {

    @Bean
    public Bucket defaultBucket(AppProperties properties) {

        Bandwidth limit = Bandwidth.classic(
                properties.getRateLimit().getCapacity(),
                Refill.intervally(
                        properties.getRateLimit().getRefillTokens(),
                        Duration.ofMinutes(
                                properties.getRateLimit().getRefillDurationMinutes()
                        )
                )
        );

        return Bucket.builder()
                .addLimit(limit)
                .build();

    }

}