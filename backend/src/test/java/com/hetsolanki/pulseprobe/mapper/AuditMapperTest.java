package com.hetsolanki.pulseprobe.mapper;

import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.model.AuditResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuditMapperTest {

    private AuditMapper auditMapper;

    @BeforeEach
    void setUp() {
        auditMapper = new AuditMapper();
    }

    @Test
    void shouldMapAuditResultToResponse() {

        AuditResult result = AuditResult.builder()
                .url("https://example.com")
                .statusCode(200)
                .title("Example Domain")
                .responseTimeMs(145)
                .contentType("text/html")
                .contentLength(1256L)
                .server("nginx")
                .build();

        AuditResponse response =
                auditMapper.toResponse(result, false);

        assertNotNull(response);

        assertEquals(
                result.getUrl(),
                response.getUrl()
        );

        assertEquals(
                result.getStatusCode(),
                response.getStatusCode()
        );

        assertEquals(
                result.getTitle(),
                response.getTitle()
        );

        assertEquals(
                result.getResponseTimeMs(),
                response.getResponseTimeMs()
        );

        assertEquals(
                result.getContentType(),
                response.getContentType()
        );

        assertEquals(
                result.getContentLength(),
                response.getContentLength()
        );

        assertEquals(
                result.getServer(),
                response.getServer()
        );

        assertFalse(response.isCached());

        assertNotNull(response.getRequestId());

        assertNotNull(response.getTimestamp());

    }

    @Test
    void shouldMapCachedResponse() {

        AuditResult result = AuditResult.builder()
                .url("https://example.com")
                .statusCode(200)
                .build();

        AuditResponse response =
                auditMapper.toResponse(result, true);

        assertTrue(response.isCached());

    }

}