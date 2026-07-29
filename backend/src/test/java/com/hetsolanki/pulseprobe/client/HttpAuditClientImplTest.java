package com.hetsolanki.pulseprobe.client;

import com.hetsolanki.pulseprobe.exception.AuditFailedException;
import com.hetsolanki.pulseprobe.exception.AuditTimeoutException;
import com.hetsolanki.pulseprobe.model.AuditResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class HttpAuditClientImplTest {

    private HttpClient httpClient;
    private HttpAuditClientImpl client;

    @BeforeEach
    void setUp() {
        httpClient = mock(HttpClient.class);
        client = new HttpAuditClientImpl(httpClient);
    }

    @SuppressWarnings("unchecked")
    @Test
    void shouldAuditSuccessfully() throws Exception {

        HttpResponse<String> response = mock(HttpResponse.class);

        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn(
                "<html><head><title>Example Domain</title></head><body></body></html>"
        );

        when(response.headers()).thenReturn(
                HttpHeaders.of(
                        Map.of(
                                "Server", java.util.List.of("nginx"),
                                "Content-Type", java.util.List.of("text/html"),
                                "Content-Length", java.util.List.of("1256")
                        ),
                        (a, b) -> true
                )
        );

        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(response);

        AuditResult result =
                client.audit("https://example.com");

        assertNotNull(result);

        assertEquals(200, result.getStatusCode());

        assertEquals(
                "Example Domain",
                result.getTitle()
        );

        assertEquals(
                "text/html",
                result.getContentType()
        );

        assertEquals(
                "nginx",
                result.getServer()
        );

    }

    @Test
    void shouldThrowTimeoutException() throws Exception {

        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new HttpTimeoutException("Timeout"));

        assertThrows(
                AuditTimeoutException.class,
                () -> client.audit("https://example.com")
        );

    }

    @Test
    void shouldThrowAuditFailedException() throws Exception {

        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new IOException("Connection refused"));

        assertThrows(
                AuditFailedException.class,
                () -> client.audit("https://example.com")
        );

    }

}