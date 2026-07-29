package com.hetsolanki.pulseprobe.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.http.HttpClient;
import java.time.Duration;

@Configuration
public class HttpClientConfig {

    @Bean
    public HttpClient httpClient(AppProperties properties) {

        return HttpClient.newBuilder()
                .connectTimeout(
                        Duration.ofSeconds(
                                properties.getTimeout().getSeconds()
                        )
                )
                .followRedirects(HttpClient.Redirect.NORMAL)
                .version(HttpClient.Version.HTTP_2)
                .build();

    }

}