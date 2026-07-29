package com.hetsolanki.pulseprobe.exception;

public class AuditFailedException extends PulseProbeException {

    public AuditFailedException(String message) {
        super(message);
    }

    public AuditFailedException(String message, Throwable cause) {
        super(message, cause);
    }

}