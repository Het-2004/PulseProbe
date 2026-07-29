package com.hetsolanki.pulseprobe.model;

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
public class AuditResult {

    /**
     * Requested URL
     */
    private String url;

    /**
     * HTTP status code
     */
    private int statusCode;

    /**
     * HTML title
     */
    private String title;

    /**
     * Content-Type header
     */
    private String contentType;

    /**
     * Content-Length header
     */
    private long contentLength;

    /**
     * Server header
     */
    private String server;

    /**
     * Complete HTML body
     */
    private String html;

    /**
     * Total response time
     */
    private long responseTimeMs;

}