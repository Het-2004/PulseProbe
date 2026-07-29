package com.hetsolanki.pulseprobe.util;

public final class ResponseTimeCalculator {

    private ResponseTimeCalculator() {
    }

    public static long elapsedMillis(long startNanoTime) {

        return (System.nanoTime() - startNanoTime) / 1_000_000;

    }

}