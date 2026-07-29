package com.hetsolanki.pulseprobe.client;

import com.hetsolanki.pulseprobe.constants.AppConstants;
import com.hetsolanki.pulseprobe.exception.AuditFailedException;
import com.hetsolanki.pulseprobe.exception.AuditTimeoutException;
import com.hetsolanki.pulseprobe.model.AuditResult;
import com.hetsolanki.pulseprobe.util.HeaderExtractor;
import com.hetsolanki.pulseprobe.util.HtmlParser;
import com.hetsolanki.pulseprobe.util.ResponseTimeCalculator;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;

@Component
public class HttpAuditClientImpl implements HttpAuditClient {

    private final HttpClient httpClient;

    public HttpAuditClientImpl(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public AuditResult audit(String url) {

        long start = System.nanoTime();

        try {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", AppConstants.USER_AGENT)
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            return AuditResult.builder()
                    .url(url)
                    .statusCode(response.statusCode())
                    .title(HtmlParser.extractTitle(response.body()))
                    .contentType(
                            HeaderExtractor.getContentType(response.headers())
                    )
                    .contentLength(
                            HeaderExtractor.getContentLength(response.headers())
                    )
                    .server(
                            HeaderExtractor.getServer(response.headers())
                    )
                    .html(response.body())
                    .responseTimeMs(
                            ResponseTimeCalculator.elapsedMillis(start)
                    )
                    .build();

        }

        catch (HttpTimeoutException ex) {

            throw new AuditTimeoutException(
                    "Audit request timed out."
            );

        }

        catch (IOException | InterruptedException ex) {

            Thread.currentThread().interrupt();

            throw new AuditFailedException(
                    "Unable to audit URL.",
                    ex
            );

        }

    }

}