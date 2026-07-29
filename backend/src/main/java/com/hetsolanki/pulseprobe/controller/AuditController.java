package com.hetsolanki.pulseprobe.controller;

import com.hetsolanki.pulseprobe.constants.ApiConstants;
import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.dto.response.ApiResponse;
import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.service.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.API_BASE)
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @PostMapping("/audit")
    public ResponseEntity<ApiResponse<AuditResponse>> audit(
            @Valid @RequestBody AuditRequest request,
            HttpServletRequest servletRequest) {

        String clientId = servletRequest.getRemoteAddr();

        AuditResponse response =
                auditService.audit(request, clientId);

        ApiResponse<AuditResponse> apiResponse =
                ApiResponse.<AuditResponse>builder()
                        .success(true)
                        .data(response)
                        .error(null)
                        .build();

        return ResponseEntity.ok(apiResponse);

    }

}