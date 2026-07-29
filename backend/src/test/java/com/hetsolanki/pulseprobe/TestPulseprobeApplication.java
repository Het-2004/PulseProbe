package com.hetsolanki.pulseprobe;

import org.springframework.boot.SpringApplication;

public class TestPulseprobeApplication {

	public static void main(String[] args) {
		SpringApplication.from(PulseprobeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
