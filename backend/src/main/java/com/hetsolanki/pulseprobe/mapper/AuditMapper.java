package com.hetsolanki.pulseprobe.mapper;

import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.model.AuditResult;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class AuditMapper {

    public AuditResponse toResponse(AuditResult result, boolean cached) {

        return AuditResponse.builder()
                .requestId(UUID.randomUUID().toString())
                .timestamp(Instant.now().toString())
                .url(result.getUrl())
                .statusCode(result.getStatusCode())
                .title(result.getTitle())
                .responseTimeMs(result.getResponseTimeMs())
                .cached(cached)
                .contentType(result.getContentType())
                .contentLength(result.getContentLength())
                .server(result.getServer())
                .build();

    }

}