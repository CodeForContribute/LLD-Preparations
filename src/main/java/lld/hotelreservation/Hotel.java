package lld.hotelreservation;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Hotel {
    private final String name;
    private final List<Room> rooms;
    private final Map<String, HotelReservation> reservations;
    private final AtomicInteger counter = new AtomicInteger(0);

    public Hotel(String name) {
        this.name = name;
        this.rooms = new CopyOnWriteArrayList<>();
        this.reservations = new ConcurrentHashMap<>();
    }

    public void addRoom(Room room) { rooms.add(room); }

    public List<Room> searchAvailable(RoomType type, LocalDate checkIn, LocalDate checkOut) {
        return rooms.stream()
                .filter(r -> r.getType() == type && r.isAvailable(checkIn, checkOut))
                .collect(Collectors.toList());
    }

    public HotelReservation bookRoom(String guestName, String roomNumber,
                                      LocalDate checkIn, LocalDate checkOut) {
        Room room = rooms.stream().filter(r -> r.getRoomNumber().equals(roomNumber))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Room not found"));

        if (!room.tryBook(checkIn, checkOut)) {
            throw new IllegalStateException("Room not available for requested dates");
        }

        String resId = "HR-" + counter.incrementAndGet();
        HotelReservation reservation = new HotelReservation(resId, guestName, room, checkIn, checkOut);
        reservations.put(resId, reservation);
        System.out.println("Reservation " + resId + ": " + guestName + " in Room " + roomNumber
                + " (" + room.getType() + ") $" + reservation.getTotalCost());
        return reservation;
    }

    public void cancelReservation(String reservationId) {
        cancelReservation(reservationId, null);
    }

    /** Cancellation with policy-driven partial refund. */
    public double cancelReservation(String reservationId, CancellationPolicy policy) {
        HotelReservation res = reservations.get(reservationId);
        if (res == null) throw new IllegalArgumentException("Reservation not found");
        if (policy == null) {
            res.cancel();
            System.out.println("Reservation " + reservationId + " cancelled (no refund policy)");
            return 0;
        }
        double refund = res.cancel(policy);
        System.out.println("Reservation " + reservationId + " cancelled. Refund: $"
                + String.format("%.2f", refund) + " of $" + res.getTotalCost());
        return refund;
    }
}
