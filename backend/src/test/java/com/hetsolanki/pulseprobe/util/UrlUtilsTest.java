package com.hetsolanki.pulseprobe.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UrlUtilsTest {

    @Test
    void shouldExtractHostFromHttpsUrl() {

        String host = UrlUtils.extractHost(
                "https://example.com/path"
        );

        assertEquals("example.com", host);

    }

    @Test
    void shouldExtractHostFromHttpUrl() {

        String host = UrlUtils.extractHost(
                "http://google.com"
        );

        assertEquals("google.com", host);

    }

    @Test
    void shouldNormalizeUrl() {

        String normalized = UrlUtils.normalize(
                "https://example.com/a/../b"
        );

        assertEquals(
                "https://example.com/b",
                normalized
        );

    }

    @Test
    void shouldReturnSameUrlIfAlreadyNormalized() {

        String normalized = UrlUtils.normalize(
                "https://example.com/index.html"
        );

        assertEquals(
                "https://example.com/index.html",
                normalized
        );

    }

    @Test
    void shouldReturnNullForNullInput() {

        assertNull(
                UrlUtils.extractHost(null)
        );

    }

    @Test
    void shouldReturnNullForInvalidUrl() {

        assertNull(
                UrlUtils.extractHost("not-a-url")
        );

    }

    @Test
    void shouldReturnOriginalForInvalidNormalize() {

        String value = UrlUtils.normalize(
                "invalid-url"
        );

        assertEquals(
                "invalid-url",
                value
        );

    }

}