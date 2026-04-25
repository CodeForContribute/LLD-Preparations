package lld.moviebooking;

import java.util.List;

public class Booking {
    private final String bookingId;
    private final Show show;
    private final List<Seat> seats;
    private final String customerName;
    private final double totalPrice;
    private BookingStatus status;

    public Booking(String bookingId, Show show, List<Seat> seats, String customerName) {
        this.bookingId = bookingId;
        this.show = show;
        this.seats = seats;
        this.customerName = customerName;
        this.totalPrice = seats.stream().mapToDouble(s -> s.getType().getPrice()).sum();
        this.status = BookingStatus.CONFIRMED;
    }

    public void cancel() {
        this.status = BookingStatus.CANCELLED;
        seats.forEach(Seat::cancel);
    }

    public String getBookingId() { return bookingId; }
    public double getTotalPrice() { return totalPrice; }
    public BookingStatus getStatus() { return status; }
    public List<Seat> getSeats() { return seats; }
}
