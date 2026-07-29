package com.hetsolanki.pulseprobe.util;

import java.net.URI;

public final class UrlUtils {

    private UrlUtils() {
    }

    public static String normalize(String url) {

        if (url == null) {
            return null;
        }

        try {
            return URI.create(url)
                    .normalize()
                    .toString();
        } catch (Exception e) {
            return url;
        }

    }

    public static String extractHost(String url) {

        if (url == null) {
            return null;
        }

        try {
            return URI.create(url).getHost();
        } catch (Exception e) {
            return null;
        }

    }

}