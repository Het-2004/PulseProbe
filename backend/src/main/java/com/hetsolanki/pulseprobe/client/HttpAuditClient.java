package com.hetsolanki.pulseprobe.client;

import com.hetsolanki.pulseprobe.model.AuditResult;

public interface HttpAuditClient {

    AuditResult audit(String url);

}