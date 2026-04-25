package lld.airlinebooking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Flight {
    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final LocalDateTime departure;
    private final LocalDateTime arrival;
    private final List<Seat> seats;

    public Flight(String flightNumber, String origin, String destination,
                  LocalDateTime departure, LocalDateTime arrival) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departure = departure;
        this.arrival = arrival;
        this.seats = new ArrayList<>();
    }

    public void addSeats(SeatClass seatClass, int count, String prefix) {
        for (int i = 1; i <= count; i++) {
            seats.add(new Seat(prefix + i, seatClass));
        }
    }

    public List<Seat> getAvailableSeats(SeatClass seatClass) {
        return seats.stream()
                .filter(s -> s.getSeatClass() == seatClass && !s.isBooked())
                .collect(Collectors.toList());
    }

    public Seat findSeat(String seatNumber) {
        return seats.stream().filter(s -> s.getSeatNumber().equals(seatNumber)).findFirst().orElse(null);
    }

    public String getFlightNumber() { return flightNumber; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public LocalDateTime getDeparture() { return departure; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM dd HH:mm");
        return flightNumber + ": " + origin + " -> " + destination + " (" + departure.format(fmt) + ")";
    }
}
