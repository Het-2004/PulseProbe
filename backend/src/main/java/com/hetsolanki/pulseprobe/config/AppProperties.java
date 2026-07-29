package com.hetsolanki.pulseprobe.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "pulseprobe")
public class AppProperties {

    private Cache cache = new Cache();

    private Timeout timeout = new Timeout();

    private RateLimit rateLimit = new RateLimit();

    private Concurrency concurrency = new Concurrency();

    @Getter
    @Setter
    public static class Cache {

        private int ttlMinutes = 10;

    }

    @Getter
    @Setter
    public static class Timeout {

        private int seconds = 5;

    }

    @Getter
    @Setter
    public static class RateLimit {

        private long capacity = 100;

        private long refillTokens = 100;

        private long refillDurationMinutes = 1;

    }

    @Getter
    @Setter
    public static class Concurrency {

        private int maxRequests = 100;

    }

}