package com.hetsolanki.pulseprobe.constants;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String INVALID_URL =
            "Invalid URL.";

    public static final String URL_REQUIRED =
            "URL is required.";

    public static final String URL_NOT_ALLOWED =
            "Access to localhost or private IP addresses is not allowed.";

    public static final String AUDIT_TIMEOUT =
            "The audit request timed out.";

    public static final String RATE_LIMIT_EXCEEDED =
            "Rate limit exceeded. Please try again later.";

    public static final String CONCURRENCY_LIMIT_EXCEEDED =
            "Server is busy processing requests. Please retry.";

    public static final String AUDIT_FAILED =
            "Unable to audit the requested URL.";

    public static final String INTERNAL_SERVER_ERROR =
            "An unexpected error occurred.";

}