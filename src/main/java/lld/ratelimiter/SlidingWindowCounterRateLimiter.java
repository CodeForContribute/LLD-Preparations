package lld.ratelimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowCounterRateLimiter implements RateLimiter {
    private final int maxRequests;
    private final long windowMillis;
    private final Map<String, WindowCounter> counters = new ConcurrentHashMap<>();

    public SlidingWindowCounterRateLimiter(int maxRequests, long windowMillis) {
        this.maxRequests = maxRequests;
        this.windowMillis = windowMillis;
    }

    @Override
    public boolean allowRequest(String clientId) {
        WindowCounter counter = counters.computeIfAbsent(clientId, k -> new WindowCounter());
        return counter.tryAcquire();
    }

    private class WindowCounter {
        private long currentWindowStart;
        private int currentCount;
        private long previousWindowStart;
        private int previousCount;

        WindowCounter() {
            this.currentWindowStart = getWindowStart(System.currentTimeMillis());
            this.currentCount = 0;
            this.previousWindowStart = currentWindowStart - windowMillis;
            this.previousCount = 0;
        }

        synchronized boolean tryAcquire() {
            long now = System.currentTimeMillis();
            long activeWindowStart = getWindowStart(now);
            rollWindowIfNeeded(activeWindowStart);

            double weight = 1.0 - ((double) (now - currentWindowStart) / windowMillis);
            double estimatedCount = currentCount + (previousCount * Math.max(0, weight));

            if (estimatedCount >= maxRequests) {
                return false;
            }

            currentCount++;
            return true;
        }

        private void rollWindowIfNeeded(long activeWindowStart) {
            if (activeWindowStart == currentWindowStart) {
                return;
            }

            if (activeWindowStart - currentWindowStart >= windowMillis * 2) {
                previousWindowStart = activeWindowStart - windowMillis;
                previousCount = 0;
                currentWindowStart = activeWindowStart;
                currentCount = 0;
                return;
            }

            previousWindowStart = currentWindowStart;
            previousCount = currentCount;
            currentWindowStart = activeWindowStart;
            currentCount = 0;
        }
    }

    private long getWindowStart(long timestamp) {
        return (timestamp / windowMillis) * windowMillis;
    }
}
