package lld.hotelreservation;

import java.time.LocalDate;
import java.util.List;

/**
 * HOTEL RESERVATION SYSTEM - Asked by: Booking.com, Airbnb, Amazon
 *
 * APPROACH:
 * 1. Room tracks booked date ranges; available if no overlap with requested dates
 * 2. DateRange.overlaps() handles all overlap cases cleanly
 * 3. Hotel manages rooms, search, booking, and cancellation
 * 4. Reservation calculates cost from room type's nightly rate
 *
 * KEY DESIGN DECISIONS:
 * - DateRange class encapsulates overlap logic (reusable pattern)
 * - Room stores list of booked DateRanges (not just a boolean)
 * - This supports multiple non-overlapping bookings per room
 * - Search filters by type AND date availability
 * - Cancel removes the DateRange, freeing the room for those dates
 *
 * DESIGN PATTERNS: Strategy (pricing), Observer (booking confirmation emails)
 */
public class Demo {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Grand Hotel");
        hotel.addRoom(new Room("101", RoomType.SINGLE));
        hotel.addRoom(new Room("102", RoomType.SINGLE));
        hotel.addRoom(new Room("201", RoomType.DOUBLE));
        hotel.addRoom(new Room("301", RoomType.SUITE));
        hotel.addRoom(new Room("302", RoomType.DELUXE));

        LocalDate today = LocalDate.now();
        LocalDate checkIn = today.plusDays(5);
        LocalDate checkOut = today.plusDays(8);

        List<Room> available = hotel.searchAvailable(RoomType.SINGLE, checkIn, checkOut);
        System.out.println("Available single rooms: " + available.size());

        HotelReservation r1 = hotel.bookRoom("Alice", "101", checkIn, checkOut);
        HotelReservation r2 = hotel.bookRoom("Bob", "301", checkIn, checkIn.plusDays(5));

        System.out.println("\nAvailable singles now: "
                + hotel.searchAvailable(RoomType.SINGLE, checkIn, checkOut).size());

        // Standard policy with 5 days remaining → 50% refund.
        hotel.cancelReservation(r1.getReservationId(), CancellationPolicy.standard());
        System.out.println("Available singles after cancel: "
                + hotel.searchAvailable(RoomType.SINGLE, checkIn, checkOut).size());

        // Strict policy on r2 (5 days out) → 0% refund.
        hotel.cancelReservation(r2.getReservationId(), CancellationPolicy.strict());
    }
}
