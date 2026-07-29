package com.hetsolanki.pulseprobe.exception;

public class RateLimitExceededException extends PulseProbeException {

    public RateLimitExceededException(String message) {
        super(message);
    }

}