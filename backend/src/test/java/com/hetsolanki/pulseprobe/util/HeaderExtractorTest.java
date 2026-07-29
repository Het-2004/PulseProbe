package com.hetsolanki.pulseprobe.util;

import org.junit.jupiter.api.Test;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HeaderExtractorTest {

    @Test
    void shouldExtractServerHeader() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(
                        "Server", List.of("nginx")
                ),
                (a, b) -> true
        );

        assertEquals(
                "nginx",
                HeaderExtractor.getServer(headers)
        );

    }

    @Test
    void shouldExtractContentType() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(
                        "Content-Type", List.of("text/html")
                ),
                (a, b) -> true
        );

        assertEquals(
                "text/html",
                HeaderExtractor.getContentType(headers)
        );

    }

    @Test
    void shouldExtractContentLength() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(
                        "Content-Length", List.of("12345")
                ),
                (a, b) -> true
        );

        assertEquals(
                12345L,
                HeaderExtractor.getContentLength(headers)
        );

    }

    @Test
    void shouldReturnUnknownServerWhenMissing() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(),
                (a, b) -> true
        );

        assertEquals(
                "Unknown",
                HeaderExtractor.getServer(headers)
        );

    }

    @Test
    void shouldReturnUnknownContentTypeWhenMissing() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(),
                (a, b) -> true
        );

        assertEquals(
                "Unknown",
                HeaderExtractor.getContentType(headers)
        );

    }

    @Test
    void shouldReturnZeroContentLengthWhenMissing() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(),
                (a, b) -> true
        );

        assertEquals(
                0L,
                HeaderExtractor.getContentLength(headers)
        );

    }

    @Test
    void shouldReturnZeroForInvalidContentLength() {

        HttpHeaders headers = HttpHeaders.of(
                Map.of(
                        "Content-Length",
                        List.of("invalid-number")
                ),
                (a, b) -> true
        );

        assertEquals(
                0L,
                HeaderExtractor.getContentLength(headers)
        );

    }

}