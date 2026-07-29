package com.hetsolanki.pulseprobe.controller;

import com.hetsolanki.pulseprobe.constants.ApiConstants;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping(ApiConstants.HEALTH)
    public Map<String, Object> health() {

        return Map.of(
                "status", "UP",
                "service", "PulseProbe",
                "timestamp", Instant.now().toString()
        );

    }

}