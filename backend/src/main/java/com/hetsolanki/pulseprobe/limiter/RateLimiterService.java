package com.hetsolanki.pulseprobe.limiter;

public interface RateLimiterService {

    /**
     * Checks whether the request from the given client is allowed.
     *
     * @param clientId Client identifier (typically IP address)
     * @return true if allowed, false otherwise
     */
    boolean tryConsume(String clientId);

}