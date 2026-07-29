package com.hetsolanki.pulseprobe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditResponse {

    private String requestId;

    private String timestamp;

    private String url;

    private int statusCode;

    private String title;

    private long responseTimeMs;

    private boolean cached;

    private String contentType;

    private long contentLength;

    private String server;

}