package lld.airlinebooking;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class BookingService {
    private final Map<String, Flight> flights = new java.util.concurrent.ConcurrentHashMap<>();
    private final List<BoardingPass> bookings = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final AtomicInteger refCounter = new AtomicInteger(1000);
    private FareRule fareRule = FareRule.standard();

    public void setFareRule(FareRule fareRule) { this.fareRule = fareRule; }

    public void addFlight(Flight flight) { flights.put(flight.getFlightNumber(), flight); }

    public List<Flight> searchFlights(String origin, String destination) {
        return flights.values().stream()
                .filter(f -> f.getOrigin().equals(origin) && f.getDestination().equals(destination))
                .collect(Collectors.toList());
    }

    public BoardingPass bookFlight(Passenger passenger, String flightNumber,
                                    String seatNumber) {
        Flight flight = flights.get(flightNumber);
        if (flight == null) throw new IllegalArgumentException("Flight not found");

        Seat seat = flight.findSeat(seatNumber);
        if (seat == null) throw new IllegalArgumentException("Seat not found");
        if (!seat.book()) throw new IllegalStateException("Seat already booked");

        String ref = "BK" + refCounter.incrementAndGet();
        BoardingPass pass = new BoardingPass.Builder()
                .bookingRef(ref)
                .passengerName(passenger.getName())
                .flightNumber(flightNumber)
                .origin(flight.getOrigin())
                .destination(flight.getDestination())
                .seatNumber(seatNumber)
                .seatClass(seat.getSeatClass())
                .price(fareRule.calculate(flight, seat.getSeatClass(), java.time.LocalDateTime.now()))
                .gate("G" + (ThreadLocalRandom.current().nextInt(20) + 1))
                .build();

        bookings.add(pass);
        return pass;
    }
}
