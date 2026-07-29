package com.hetsolanki.pulseprobe.service;

import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.dto.response.AuditResponse;

public interface AuditService {

    AuditResponse audit(AuditRequest request, String clientId);

}