package com.hetsolanki.pulseprobe.service;

import com.hetsolanki.pulseprobe.cache.AuditCacheService;
import com.hetsolanki.pulseprobe.client.HttpAuditClient;
import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.exception.InvalidUrlException;
import com.hetsolanki.pulseprobe.limiter.ConcurrencyLimiter;
import com.hetsolanki.pulseprobe.limiter.RateLimiterService;
import com.hetsolanki.pulseprobe.mapper.AuditMapper;
import com.hetsolanki.pulseprobe.model.AuditResult;
import com.hetsolanki.pulseprobe.service.impl.AuditServiceImpl;
import com.hetsolanki.pulseprobe.validator.UrlValidator;
import com.hetsolanki.pulseprobe.validator.ValidationError;
import com.hetsolanki.pulseprobe.validator.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class AuditServiceImplTest {

    private UrlValidator urlValidator;
    private RateLimiterService rateLimiterService;
    private ConcurrencyLimiter concurrencyLimiter;
    private AuditCacheService cacheService;
    private HttpAuditClient httpAuditClient;
    private AuditMapper auditMapper;

    private AuditServiceImpl auditService;

    @BeforeEach
    void setup() {

        urlValidator = mock(UrlValidator.class);
        rateLimiterService = mock(RateLimiterService.class);
        concurrencyLimiter = mock(ConcurrencyLimiter.class);
        cacheService = mock(AuditCacheService.class);
        httpAuditClient = mock(HttpAuditClient.class);
        auditMapper = mock(AuditMapper.class);

        auditService = new AuditServiceImpl(
                urlValidator,
                rateLimiterService,
                concurrencyLimiter,
                cacheService,
                httpAuditClient,
                auditMapper
        );
    }

    @Test
    void shouldAuditSuccessfully() {

        AuditRequest request = new AuditRequest();
        request.setUrl("https://example.com");

        ValidationResult validation =
                ValidationResult.builder()
                        .valid(true)
                        .error(ValidationError.NONE)
                        .message("")
                        .build();

        AuditResult result =
                AuditResult.builder()
                        .url("https://example.com")
                        .statusCode(200)
                        .title("Example Domain")
                        .responseTimeMs(120)
                        .contentType("text/html")
                        .contentLength(1000L)
                        .server("nginx")
                        .build();

        AuditResponse response =
                AuditResponse.builder()
                        .url("https://example.com")
                        .statusCode(200)
                        .build();

        when(urlValidator.validate(anyString()))
                .thenReturn(validation);

        when(rateLimiterService.tryConsume(anyString()))
                .thenReturn(true);

        when(concurrencyLimiter.tryAcquire())
                .thenReturn(true);

        when(cacheService.get(anyString()))
                .thenReturn(null);

        when(httpAuditClient.audit(anyString()))
                .thenReturn(result);

        when(auditMapper.toResponse(any(), eq(false)))
                .thenReturn(response);

        AuditResponse actual =
                auditService.audit(request, "127.0.0.1");

        assertNotNull(actual);
        assertEquals(200, actual.getStatusCode());

        verify(cacheService).put(anyString(), any());

    }

    @Test
    void shouldThrowInvalidUrlException() {

        AuditRequest request = new AuditRequest();
        request.setUrl("abc");

        ValidationResult validation =
                ValidationResult.builder()
                        .valid(false)
                        .error(ValidationError.INVALID_FORMAT)
                        .message("Invalid URL")
                        .build();

        when(urlValidator.validate(anyString()))
                .thenReturn(validation);

        assertThrows(
                InvalidUrlException.class,
                () -> auditService.audit(request, "127.0.0.1")
        );

    }

}