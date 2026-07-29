package com.hetsolanki.pulseprobe.cache;

import com.hetsolanki.pulseprobe.model.AuditResult;

public interface AuditCacheService {

    AuditResult get(String url);

    void put(String url, AuditResult result);

    void evict(String url);

    void clear();

}