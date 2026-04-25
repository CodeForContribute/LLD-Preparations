package lld.ratelimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class FixedWindowRateLimiter implements RateLimiter {
    private final int maxRequests;
    private final long windowMillis;
    private final Map<String, FixedWindowCounter> counters = new ConcurrentHashMap<>();

    public FixedWindowRateLimiter(int maxRequests, long windowMillis) {
        this.maxRequests = maxRequests;
        this.windowMillis = windowMillis;
    }

    @Override
    public boolean allowRequest(String clientId) {
        long now = System.currentTimeMillis();
        FixedWindowCounter counter = counters.computeIfAbsent(
                clientId,
                k -> new FixedWindowCounter(getWindowStart(now), maxRequests)
        );
        return counter.tryAcquire(now);
    }

    private long getWindowStart(long timestamp) {
        return (timestamp / windowMillis) * windowMillis;
    }

    private class FixedWindowCounter {
        private final int limit;
        private long windowStart;
        private AtomicInteger requestCount;

        FixedWindowCounter(long windowStart, int limit) {
            this.windowStart = windowStart;
            this.limit = limit;
            this.requestCount = new AtomicInteger(0);
        }

        synchronized boolean tryAcquire(long now) {
            long currentWindowStart = getWindowStart(now);
            if (currentWindowStart != windowStart) {
                windowStart = currentWindowStart;
                requestCount = new AtomicInteger(0);
            }

            if (requestCount.get() >= limit) {
                return false;
            }

            requestCount.incrementAndGet();
            return true;
        }
    }
}
