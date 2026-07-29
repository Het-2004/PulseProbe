package com.hetsolanki.pulseprobe.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Semaphore;

@Configuration
public class SemaphoreConfig {

    @Bean
    public Semaphore semaphore(AppProperties properties) {

        return new Semaphore(
                properties.getConcurrency().getMaxRequests(),
                true
        );

    }

}