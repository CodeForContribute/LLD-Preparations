package lld.practice.rateLimiter;

public interface RateLimiter {
    // it could be clientId, IP address, username etc
    boolean allowRequest(String clientId);
}

