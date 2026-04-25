package lld.hotelreservation;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class HotelReservation {
    private final String reservationId;
    private final String guestName;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final double totalCost;
    private boolean cancelled;

    public HotelReservation(String reservationId, String guestName, Room room,
                            LocalDate checkIn, LocalDate checkOut) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        long nights = Math.max(1, ChronoUnit.DAYS.between(checkIn, checkOut));
        this.totalCost = nights * room.getType().getPricePerNight();
    }

    public void cancel() {
        cancelled = true;
        room.cancelBooking(checkIn, checkOut);
    }

    /** Cancel and compute refund per the supplied policy. */
    public double cancel(CancellationPolicy policy) {
        cancelled = true;
        room.cancelBooking(checkIn, checkOut);
        double fraction = policy.refundFraction(java.time.LocalDate.now(), checkIn);
        return totalCost * fraction;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public double getTotalCost() { return totalCost; }
    public java.time.LocalDate getCheckIn() { return checkIn; }
    public java.time.LocalDate getCheckOut() { return checkOut; }
    public boolean isCancelled() { return cancelled; }
    public Room getRoom() { return room; }
}
