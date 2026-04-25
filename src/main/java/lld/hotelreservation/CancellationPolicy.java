package lld.hotelreservation;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Refund tier based on days-before-checkin at cancellation time.
 *   ≥ 7 days   → 100% refund
 *   3–6 days   → 50%
 *   1–2 days   → 25%
 *   sameday/no-show → 0%
 */
public interface CancellationPolicy {

    double refundFraction(LocalDate cancelOn, LocalDate checkIn);

    static CancellationPolicy standard() {
        return (cancelOn, checkIn) -> {
            long daysBefore = ChronoUnit.DAYS.between(cancelOn, checkIn);
            if (daysBefore >= 7) return 1.0;
            if (daysBefore >= 3) return 0.5;
            if (daysBefore >= 1) return 0.25;
            return 0.0;
        };
    }

    /** Strict policy: only > 14 days yields a full refund. */
    static CancellationPolicy strict() {
        return (cancelOn, checkIn) -> {
            long daysBefore = ChronoUnit.DAYS.between(cancelOn, checkIn);
            if (daysBefore >= 14) return 1.0;
            if (daysBefore >= 7)  return 0.5;
            return 0.0;
        };
    }
}
