package com.hetsolanki.pulseprobe.util;

import java.net.http.HttpHeaders;
import java.util.Optional;

public final class HeaderExtractor {

    private HeaderExtractor() {
    }

    public static String getServer(HttpHeaders headers) {
        return getHeader(headers, "Server");
    }

    public static String getContentType(HttpHeaders headers) {
        return getHeader(headers, "Content-Type");
    }

    public static long getContentLength(HttpHeaders headers) {

        try {
            return Long.parseLong(getHeader(headers, "Content-Length"));
        } catch (Exception ex) {
            return -1;
        }

    }

    private static String getHeader(HttpHeaders headers, String name) {

        Optional<String> value = headers.firstValue(name);

        return value.orElse("Unknown");

    }

}