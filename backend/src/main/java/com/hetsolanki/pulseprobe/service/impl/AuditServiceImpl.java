package com.hetsolanki.pulseprobe.service.impl;

import com.hetsolanki.pulseprobe.cache.AuditCacheService;
import com.hetsolanki.pulseprobe.client.HttpAuditClient;
import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.exception.ConcurrencyLimitException;
import com.hetsolanki.pulseprobe.exception.InvalidUrlException;
import com.hetsolanki.pulseprobe.exception.RateLimitExceededException;
import com.hetsolanki.pulseprobe.limiter.ConcurrencyLimiter;
import com.hetsolanki.pulseprobe.limiter.RateLimiterService;
import com.hetsolanki.pulseprobe.mapper.AuditMapper;
import com.hetsolanki.pulseprobe.model.AuditResult;
import com.hetsolanki.pulseprobe.service.AuditService;
import com.hetsolanki.pulseprobe.validator.UrlValidator;
import com.hetsolanki.pulseprobe.validator.ValidationResult;
import org.springframework.stereotype.Service;

@Service
public class AuditServiceImpl implements AuditService {

    private final UrlValidator urlValidator;
    private final RateLimiterService rateLimiterService;
    private final ConcurrencyLimiter concurrencyLimiter;
    private final AuditCacheService cacheService;
    private final HttpAuditClient httpAuditClient;
    private final AuditMapper auditMapper;

    public AuditServiceImpl(
            UrlValidator urlValidator,
            RateLimiterService rateLimiterService,
            ConcurrencyLimiter concurrencyLimiter,
            AuditCacheService cacheService,
            HttpAuditClient httpAuditClient,
            AuditMapper auditMapper) {

        this.urlValidator = urlValidator;
        this.rateLimiterService = rateLimiterService;
        this.concurrencyLimiter = concurrencyLimiter;
        this.cacheService = cacheService;
        this.httpAuditClient = httpAuditClient;
        this.auditMapper = auditMapper;
    }

    @Override
    public AuditResponse audit(AuditRequest request, String clientId) {

        ValidationResult validation = urlValidator.validate(request.getUrl());

        if (!validation.isValid()) {
            throw new InvalidUrlException(validation.getMessage());
        }

        if (!rateLimiterService.tryConsume(clientId)) {
            throw new RateLimitExceededException(
                    "Rate limit exceeded."
            );
        }

        if (!concurrencyLimiter.tryAcquire()) {
            throw new ConcurrencyLimitException(
                    "Server is busy."
            );
        }

        try {

            AuditResult cached = cacheService.get(request.getUrl());

            if (cached != null) {
                return auditMapper.toResponse(cached, true);
            }

            AuditResult result =
                    httpAuditClient.audit(request.getUrl());

            cacheService.put(request.getUrl(), result);

            return auditMapper.toResponse(result, false);

        } finally {

            concurrencyLimiter.release();

        }

    }

}