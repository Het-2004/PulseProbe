package com.hetsolanki.pulseprobe.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager(AppProperties properties) {

        CaffeineCacheManager manager = new CaffeineCacheManager("auditCache");

        manager.setCaffeine(
                Caffeine.newBuilder()
                        .expireAfterWrite(
                                properties.getCache().getTtlMinutes(),
                                TimeUnit.MINUTES
                        )
                        .maximumSize(1000)
        );

        return manager;
    }

}