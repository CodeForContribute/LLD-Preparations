package lld.moviebooking;

import java.time.LocalDateTime;
import java.util.List;

/**
 * MOVIE TICKET BOOKING (BookMyShow) - Asked by: Amazon, Flipkart, BookMyShow
 *
 * APPROACH:
 * 1. Entities: Movie, Screen (with Seats), Show (movie+screen+time), Booking
 * 2. Seat booking is synchronized to prevent double-booking
 * 3. Seats have types (Regular, Premium, VIP) with different prices
 * 4. BookingService manages shows and bookings atomically
 * 5. If any seat in a group fails to book, rollback all
 *
 * KEY DESIGN DECISIONS:
 * - Synchronized seat.book() prevents race conditions
 * - Booking groups multiple seats into one transaction
 * - Price calculated from seat types (Strategy pattern applicable for dynamic pricing)
 * - Rollback on partial failure ensures consistency
 *
 * DESIGN PATTERNS: Observer (notifications), Strategy (pricing), Singleton (service)
 */
public class Demo {
    public static void main(String[] args) {
        Movie movie = new Movie("M1", "Inception", 148);
        Screen screen = new Screen(1, 5, 3, 2, 10); // 5 regular, 3 premium, 2 VIP rows
        Show show = new Show("S1", movie, screen, LocalDateTime.now().plusHours(3));

        BookingService service = new BookingService();
        service.addShow(show);

        List<Seat> available = screen.getAvailableSeats();
        System.out.println("Available seats: " + available.size());

        // Book 3 regular seats
        Booking b1 = service.bookSeats("S1", available.subList(0, 3), "Alice");

        // Book 2 premium seats
        List<Seat> premiumSeats = available.stream()
                .filter(s -> s.getType() == SeatType.PREMIUM && !s.isBooked())
                .limit(2).toList();
        Booking b2 = service.bookSeats("S1", premiumSeats, "Bob");

        System.out.println("\nAvailable after bookings: " + screen.getAvailableSeats().size());

        // Cancel first booking
        service.cancelBooking(b1.getBookingId());
        System.out.println("Available after cancel: " + screen.getAvailableSeats().size());
    }
}
