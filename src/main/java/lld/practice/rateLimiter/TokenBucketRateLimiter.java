package lld.practice.rateLimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter implements RateLimiter {

    private final int maxTokens;
    private final double refillRatePerSecond;
    private final Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();

    public TokenBucketRateLimiter(final int maxTokens, final double refillRatePerSecond) {
        this.maxTokens = maxTokens;
        this.refillRatePerSecond = refillRatePerSecond;
    }

    @Override
    public boolean allowRequest(String clientId) {
        TokenBucket bucket = buckets.computeIfAbsent(clientId, k-> new TokenBucket(maxTokens, refillRatePerSecond));
        return bucket.tryConsume();
    }

    private static class TokenBucket {
        private double tokens;
        private final int maxTokens;
        private final double refillRate;
        private long lastRefillTime;

        TokenBucket(int maxTokens, double refillRate) {
            this.maxTokens = maxTokens;
            this.refillRate = refillRate;
            this.tokens = maxTokens;
            this.lastRefillTime = System.nanoTime();
        }

        synchronized boolean tryConsume(){
            refill();
            if (tokens >= 1){
                tokens--;
                return true;
            }
            return false;
        }

        private void refill(){
            long now = System.nanoTime();
            double elapsed = ( now - lastRefillTime) / 1_000_000_000.0;// secs
            tokens = Math.min(maxTokens, tokens + elapsed * refillRate);
            lastRefillTime = now;
        }
    }
}
