package com.hetsolanki.pulseprobe.exception;

public abstract class PulseProbeException extends RuntimeException {

    public PulseProbeException(String message) {
        super(message);
    }

    public PulseProbeException(String message, Throwable cause) {
        super(message, cause);
    }

}