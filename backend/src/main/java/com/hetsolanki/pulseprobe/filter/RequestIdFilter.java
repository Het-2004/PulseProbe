package com.hetsolanki.pulseprobe.filter;

import com.hetsolanki.pulseprobe.constants.AppConstants;
import com.hetsolanki.pulseprobe.util.RequestIdGenerator;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestIdFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String requestId = RequestIdGenerator.generate();

        MDC.put(AppConstants.MDC_REQUEST_ID, requestId);

        response.setHeader("X-Request-Id", requestId);

        try {

            filterChain.doFilter(request, response);

        } finally {

            MDC.remove(AppConstants.MDC_REQUEST_ID);

        }

    }

}