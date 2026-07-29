package com.hetsolanki.pulseprobe.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.hetsolanki.pulseprobe.constants.CacheConstants;
import com.hetsolanki.pulseprobe.model.AuditResult;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
public class AuditCacheServiceImpl implements AuditCacheService {

    private final Cache<String, AuditResult> cache;

    @SuppressWarnings("unchecked")
    public AuditCacheServiceImpl(CacheManager cacheManager) {

        org.springframework.cache.Cache springCache =
                cacheManager.getCache(CacheConstants.AUDIT_CACHE);

        if (springCache == null) {
            throw new IllegalStateException("Audit cache is not configured.");
        }

        this.cache = (Cache<String, AuditResult>) springCache.getNativeCache();
    }

    @Override
    public AuditResult get(String url) {

        return cache.getIfPresent(url);

    }

    @Override
    public void put(String url, AuditResult result) {

        cache.put(url, result);

    }

    @Override
    public void evict(String url) {

        cache.invalidate(url);

    }

    @Override
    public void clear() {

        cache.invalidateAll();

    }

}