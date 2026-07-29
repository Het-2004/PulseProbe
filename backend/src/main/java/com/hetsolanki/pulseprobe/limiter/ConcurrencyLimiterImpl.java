package com.hetsolanki.pulseprobe.limiter;

import org.springframework.stereotype.Service;

import java.util.concurrent.Semaphore;

@Service
public class ConcurrencyLimiterImpl implements ConcurrencyLimiter {

    private final Semaphore semaphore;

    public ConcurrencyLimiterImpl(Semaphore semaphore) {
        this.semaphore = semaphore;
    }

    @Override
    public boolean tryAcquire() {

        return semaphore.tryAcquire();

    }

    @Override
    public void release() {

        semaphore.release();

    }

}