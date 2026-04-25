package lld.practice.rateLimiter;

/**
 * RATE LIMITER - Asked by: Uber, Amazon, Stripe, Google
 * <p>
 * APPROACH:
 * Common rate limiting algorithms implemented:
 * <p>
 * 1. TOKEN BUCKET:
 * - Bucket holds tokens, refills at fixed rate
 * - Each request consumes 1 token; denied if empty
 * - Allows bursts up to bucket capacity
 * - Best for: API rate limiting with burst allowance
 * <p>
 * 2. SLIDING WINDOW LOG:
 * - Track timestamp of each request in a queue
 * - Remove expired timestamps (outside window)
 * - Allow if count < max; deny otherwise
 * - Best for: Strict rate limiting without bursts
 * <p>
 * 3. FIXED WINDOW COUNTER:
 * - Count requests in the current time bucket
 * - Reset counter when a new window starts
 * - Best for: Simple and memory-efficient throttling
 * <p>
 * 4. LEAKY BUCKET:
 * - Bucket drains at a constant rate
 * - Requests are rejected when the bucket is full
 * - Best for: Smoothing traffic spikes to a steady outflow
 * <p>
 * 5. SLIDING WINDOW COUNTER:
 * - Blend previous and current fixed windows
 * - More accurate than fixed window, cheaper than sliding log
 * - Best for: Practical approximate sliding-window enforcement
 * <p>
 * KEY DESIGN DECISIONS:
 * - RateLimiter interface allows swapping algorithms (Strategy pattern)
 * - Per-client buckets/windows via ConcurrentHashMap
 * - Thread-safe with synchronized/concurrent structures
 * <p>
 * DESIGN PATTERNS: Strategy, Singleton (global limiter)
 */
public class Demo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Token Bucket (5 tokens, refill 2/sec) ===");
        RateLimiter tokenBucket = new TokenBucketRateLimiter(5, 2.0);
        for (int i = 1; i <= 8; i++) {
            System.out.println("Request " + i + ": " + (tokenBucket.allowRequest("client1") ? "ALLOWED" : "DENIED"));
        }
        Thread.sleep(2000); // Wait for refill
        System.out.println("After 2s wait:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Request " + i + ": " + (tokenBucket.allowRequest("client1") ? "ALLOWED" : "DENIED"));
        }
    }
}
