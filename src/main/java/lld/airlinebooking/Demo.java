package lld.airlinebooking;

import java.time.LocalDateTime;
import java.util.List;

/**
 * AIRLINE / FLIGHT BOOKING - Asked by: Amazon, Booking.com, MakeMyTrip
 *
 * APPROACH:
 * 1. Flight has seats organized by class (Economy, Business, First)
 * 2. Search flights by origin + destination
 * 3. Book: select seat -> synchronized booking -> generate BoardingPass
 * 4. BoardingPass built via BUILDER PATTERN (many optional fields)
 *
 * KEY DESIGN DECISIONS:
 * - Seat.book() is synchronized to prevent double-booking
 * - BoardingPass uses Builder: many fields, immutable after construction
 * - SeatClass enum holds base pricing (can be Strategy for dynamic pricing)
 * - Flight.addSeats() bulk-creates seats by class with prefix naming
 * - Search returns list; caller picks flight and seat
 *
 * DEMONSTRATES: Builder Pattern for complex immutable objects
 *
 * DESIGN PATTERNS: Builder (BoardingPass), Strategy (pricing), Observer (status)
 */
public class Demo {
    public static void main(String[] args) {
        BookingService service = new BookingService();

        Flight f1 = new Flight("AA100", "JFK", "LAX",
                LocalDateTime.now().plusDays(1).withHour(8).withMinute(0),
                LocalDateTime.now().plusDays(1).withHour(11).withMinute(30));
        f1.addSeats(SeatClass.FIRST, 10, "F");
        f1.addSeats(SeatClass.BUSINESS, 30, "B");
        f1.addSeats(SeatClass.ECONOMY, 150, "E");

        Flight f2 = new Flight("UA200", "JFK", "LAX",
                LocalDateTime.now().plusDays(1).withHour(14).withMinute(0),
                LocalDateTime.now().plusDays(1).withHour(17).withMinute(30));
        f2.addSeats(SeatClass.BUSINESS, 40, "B");
        f2.addSeats(SeatClass.ECONOMY, 180, "E");

        service.addFlight(f1);
        service.addFlight(f2);

        // Search
        List<Flight> results = service.searchFlights("JFK", "LAX");
        System.out.println("Flights from JFK to LAX:");
        results.forEach(f -> System.out.println("  " + f));

        // Book
        Passenger alice = new Passenger("P1", "Alice Smith", "US1234567");
        Passenger bob = new Passenger("P2", "Bob Jones", "US7654321");

        System.out.println("\n--- Booking flights ---");
        System.out.println("Available First Class on AA100: " + f1.getAvailableSeats(SeatClass.FIRST).size());

        BoardingPass bp1 = service.bookFlight(alice, "AA100", "F1");
        bp1.print();

        BoardingPass bp2 = service.bookFlight(bob, "AA100", "E10");
        bp2.print();
    }
}
