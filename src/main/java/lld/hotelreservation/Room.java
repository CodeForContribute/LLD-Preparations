package lld.hotelreservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private final String roomNumber;
    private final RoomType type;
    private final List<DateRange> bookedDates;

    public Room(String roomNumber, RoomType type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.bookedDates = new ArrayList<>();
    }

    public synchronized boolean isAvailable(LocalDate checkIn, LocalDate checkOut) {
        DateRange requested = new DateRange(checkIn, checkOut);
        return bookedDates.stream().noneMatch(d -> d.overlaps(requested));
    }

    /** Atomic check-and-book — prevents two concurrent callers from booking overlapping ranges. */
    public synchronized boolean tryBook(LocalDate checkIn, LocalDate checkOut) {
        if (!isAvailable(checkIn, checkOut)) return false;
        bookedDates.add(new DateRange(checkIn, checkOut));
        return true;
    }

    public synchronized void cancelBooking(LocalDate checkIn, LocalDate checkOut) {
        bookedDates.removeIf(d -> d.getStart().equals(checkIn) && d.getEnd().equals(checkOut));
    }

    public String getRoomNumber() { return roomNumber; }
    public RoomType getType() { return type; }
}
