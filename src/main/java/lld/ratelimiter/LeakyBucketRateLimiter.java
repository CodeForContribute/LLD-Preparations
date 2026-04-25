package lld.ratelimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LeakyBucketRateLimiter implements RateLimiter {
    private final int capacity;
    private final double leakRatePerSecond;
    private final Map<String, LeakyBucket> buckets = new ConcurrentHashMap<>();

    public LeakyBucketRateLimiter(int capacity, double leakRatePerSecond) {
        this.capacity = capacity;
        this.leakRatePerSecond = leakRatePerSecond;
    }

    @Override
    public boolean allowRequest(String clientId) {
        LeakyBucket bucket = buckets.computeIfAbsent(
                clientId,
                k -> new LeakyBucket(capacity, leakRatePerSecond)
        );
        return bucket.tryAddRequest();
    }

    private static class LeakyBucket {
        private final int capacity;
        private final double leakRatePerSecond;
        private double queuedRequests;
        private long lastLeakTime;

        LeakyBucket(int capacity, double leakRatePerSecond) {
            this.capacity = capacity;
            this.leakRatePerSecond = leakRatePerSecond;
            this.queuedRequests = 0;
            this.lastLeakTime = System.nanoTime();
        }

        synchronized boolean tryAddRequest() {
            leak();
            if (queuedRequests >= capacity) {
                return false;
            }
            queuedRequests++;
            return true;
        }

        private void leak() {
            long now = System.nanoTime();
            double elapsedSeconds = (now - lastLeakTime) / 1_000_000_000.0;
            double leakedRequests = elapsedSeconds * leakRatePerSecond;
            queuedRequests = Math.max(0, queuedRequests - leakedRequests);
            lastLeakTime = now;
        }
    }
}
