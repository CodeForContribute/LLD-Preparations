package lld.notification;

/**
 * Retry wrapper with exponential backoff and optional jitter.
 * Backoff: baseDelayMs * 2^(attempt-1), capped at maxDelayMs.
 */
public class RetryDecorator extends NotificationSenderDecorator {
    private final int maxRetries;
    private final long baseDelayMs;
    private final long maxDelayMs;

    public RetryDecorator(NotificationSender wrapped, int maxRetries) {
        this(wrapped, maxRetries, 50L, 2000L);
    }

    public RetryDecorator(NotificationSender wrapped, int maxRetries,
                          long baseDelayMs, long maxDelayMs) {
        super(wrapped);
        this.maxRetries = maxRetries;
        this.baseDelayMs = baseDelayMs;
        this.maxDelayMs = maxDelayMs;
    }

    @Override
    public void send(Notification notification) {
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                wrapped.send(notification);
                return;
            } catch (Exception e) {
                System.out.println("  [RETRY] Attempt " + attempt + " failed: " + e.getMessage());
                if (attempt == maxRetries) break;
                long delay = Math.min(maxDelayMs, baseDelayMs * (1L << (attempt - 1)));
                System.out.println("  [RETRY] Sleeping " + delay + "ms before retry");
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        System.out.println("  [RETRY] All " + maxRetries + " attempts exhausted!");
    }
}
