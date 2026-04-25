package lld.moviebooking;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class BookingService {
    private final Map<String, Show> shows;
    private final Map<String, Booking> bookings;
    private final AtomicInteger bookingCounter = new AtomicInteger(0);

    public BookingService() {
        this.shows = new HashMap<>();
        this.bookings = new HashMap<>();
    }

    public void addShow(Show show) { shows.put(show.getShowId(), show); }

    public synchronized Booking bookSeats(String showId, List<Seat> selectedSeats, String customerName) {
        Show show = shows.get(showId);
        if (show == null) throw new IllegalArgumentException("Show not found");

        List<Seat> acquired = new ArrayList<>();
        for (Seat seat : selectedSeats) {
            if (!seat.book()) {
                // Roll back only seats we acquired in this call.
                acquired.forEach(Seat::cancel);
                throw new IllegalStateException("Seat " + seat + " is already booked");
            }
            acquired.add(seat);
        }

        String bookingId = "BK-" + bookingCounter.incrementAndGet();
        Booking booking = new Booking(bookingId, show, selectedSeats, customerName);
        bookings.put(bookingId, booking);
        System.out.println("Booking " + bookingId + " confirmed for " + customerName
                + ". Seats: " + selectedSeats + ". Total: $" + booking.getTotalPrice());
        return booking;
    }

    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) throw new IllegalArgumentException("Booking not found");
        booking.cancel();
        System.out.println("Booking " + bookingId + " cancelled. Refund: $" + booking.getTotalPrice());
    }
}
