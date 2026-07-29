package com.hetsolanki.pulseprobe.advice;

import com.hetsolanki.pulseprobe.constants.AppConstants;
import com.hetsolanki.pulseprobe.dto.response.ApiResponse;
import com.hetsolanki.pulseprobe.dto.response.ErrorResponse;
import com.hetsolanki.pulseprobe.exception.AuditFailedException;
import com.hetsolanki.pulseprobe.exception.AuditTimeoutException;
import com.hetsolanki.pulseprobe.exception.ConcurrencyLimitException;
import com.hetsolanki.pulseprobe.exception.InvalidUrlException;
import com.hetsolanki.pulseprobe.exception.RateLimitExceededException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidUrlException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidUrl(
            InvalidUrlException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(AuditTimeoutException.class)
    public ResponseEntity<ApiResponse<Void>> handleTimeout(
            AuditTimeoutException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.REQUEST_TIMEOUT,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(RateLimitExceededException.class)
    public ResponseEntity<ApiResponse<Void>> handleRateLimit(
            RateLimitExceededException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.TOO_MANY_REQUESTS,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(ConcurrencyLimitException.class)
    public ResponseEntity<ApiResponse<Void>> handleConcurrency(
            ConcurrencyLimitException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.SERVICE_UNAVAILABLE,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(AuditFailedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuditFailed(
            AuditFailedException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                message,
                request
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleConstraint(
            ConstraintViolationException ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneric(
            Exception ex,
            HttpServletRequest request) {

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred.",
                request
        );
    }

    private ResponseEntity<ApiResponse<Void>> buildResponse(
            HttpStatus status,
            String message,
            HttpServletRequest request) {

        ErrorResponse error = ErrorResponse.builder()
                .timestamp(Instant.now().toString())
                .requestId(MDC.get(AppConstants.MDC_REQUEST_ID))
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(request.getRequestURI())
                .build();

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .success(false)
                .data(null)
                .error(error)
                .build();

        return ResponseEntity.status(status).body(response);
    }

}