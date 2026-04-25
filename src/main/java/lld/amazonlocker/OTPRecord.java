package lld.amazonlocker;

import java.time.Duration;
import java.time.Instant;

/**
 * OTP record with expiry and attempt-limit tracking.
 * Three wrong attempts OR reaching the expiry time invalidates the OTP.
 */
public class OTPRecord {
    public static final int MAX_ATTEMPTS = 3;

    private final String otp;
    private final String lockerId;
    private final Instant expiresAt;
    private int failedAttempts;
    private boolean locked;

    public OTPRecord(String otp, String lockerId, Duration ttl) {
        this.otp = otp;
        this.lockerId = lockerId;
        this.expiresAt = Instant.now().plus(ttl);
    }

    public synchronized boolean matches(String candidate) {
        if (locked || Instant.now().isAfter(expiresAt)) return false;
        if (!otp.equals(candidate)) {
            if (++failedAttempts >= MAX_ATTEMPTS) locked = true;
            return false;
        }
        return true;
    }

    public boolean isExpired() { return Instant.now().isAfter(expiresAt); }
    public boolean isLocked() { return locked; }
    public String getLockerId() { return lockerId; }
    public int getFailedAttempts() { return failedAttempts; }
}
