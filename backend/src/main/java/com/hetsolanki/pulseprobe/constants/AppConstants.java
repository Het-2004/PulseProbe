package com.hetsolanki.pulseprobe.constants;

public final class AppConstants {

    private AppConstants() {
    }

    public static final String APPLICATION_NAME = "PulseProbe";

    public static final String REQUEST_ID = "requestId";

    public static final String MDC_REQUEST_ID = "requestId";

    public static final String USER_AGENT =
            "PulseProbe/1.0";

    public static final int DEFAULT_TIMEOUT_SECONDS = 5;

    public static final int DEFAULT_CACHE_TTL_MINUTES = 10;

    public static final int DEFAULT_MAX_CONCURRENT_REQUESTS = 100;

}