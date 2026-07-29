package com.hetsolanki.pulseprobe.limiter;

public interface ConcurrencyLimiter {

    boolean tryAcquire();

    void release();

}