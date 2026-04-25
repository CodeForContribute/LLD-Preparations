package lld.airlinebooking;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Computes the actual fare for a (flight, seatClass) pair. Real airlines have
 * dozens of fare buckets; this captures the two big drivers — class multiplier
 * and days-to-departure — in one strategy interface.
 */
public interface FareRule {
    double calculate(Flight flight, SeatClass seatClass, LocalDateTime asOf);

    /** Default: base price + last-minute surcharge if departure < 7 days away. */
    static FareRule standard() {
        return (flight, seatClass, asOf) -> {
            double base = seatClass.getBasePrice();
            long daysToDeparture = Duration.between(asOf, flight.getDeparture()).toDays();
            double multiplier = 1.0;
            if (daysToDeparture < 1) multiplier = 1.75;
            else if (daysToDeparture < 7) multiplier = 1.4;
            else if (daysToDeparture < 30) multiplier = 1.1;
            return Math.round(base * multiplier * 100.0) / 100.0;
        };
    }

    /** Flat fare equal to base price; useful for tests/benchmarks. */
    static FareRule flat() {
        return (flight, seatClass, asOf) -> seatClass.getBasePrice();
    }
}
