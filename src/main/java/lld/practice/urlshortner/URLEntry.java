package lld.practice.urlshortner;

import java.time.LocalDateTime;

public class URLEntry {
    private final String shortCode;
    private final String longUrl;
    private final String createdBy;
    private final LocalDateTime createdAt;
    private final LocalDateTime expiresAt;
    private long accessCount;

    public URLEntry(String shortCode, String longUrl, String createdBy, int ttlDays) {
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
        this.expiresAt = ttlDays > 0 ? createdAt.plusDays(ttlDays) : null;
        this.accessCount = 0;
    }

    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    public void incrementAccess() {
        accessCount++;
    }

    public String getShortCode() {
        return shortCode;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public long getAccessCount() {
        return accessCount;
    }
}
