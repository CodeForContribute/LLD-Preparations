package lld.carrental;

import java.time.LocalDate;

/** Half-open interval [start, end) — same-day back-to-back bookings don't collide. */
public record DateRange(LocalDate start, LocalDate end) {
    public boolean overlaps(DateRange other) {
        return start.isBefore(other.end) && other.start.isBefore(end);
    }
}
