package com.hetsolanki.pulseprobe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan

public class PulseProbeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulseProbeApplication.class, args);
    }

}