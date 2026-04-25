package lld.parkinglot;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot {
    private static ParkingLot instance;
    private final String name;
    private final List<ParkingFloor> floors;
    private final Map<String, Ticket> activeTickets;
    private final PricingStrategy pricingStrategy;
    private final AtomicInteger ticketCounter = new AtomicInteger(0);

    private ParkingLot(String name, List<ParkingFloor> floors, PricingStrategy pricingStrategy) {
        this.name = name;
        this.floors = floors;
        this.activeTickets = new ConcurrentHashMap<>();
        this.pricingStrategy = pricingStrategy;
    }

    public static synchronized ParkingLot getInstance(String name, List<ParkingFloor> floors, PricingStrategy strategy) {
        if (instance == null) {
            instance = new ParkingLot(name, floors, strategy);
        }
        return instance;
    }

    public static void resetInstance() { instance = null; }

    /**
     * Thread-safe: relies on ParkingSpot.tryPark() as an atomic claim.
     * Multiple concurrent callers racing for the same last spot will see
     * exactly one winner — the others iterate to the next candidate.
     */
    public Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            Ticket ticket = floor.tryParkOnFloor(vehicle, this::newTicketId);
            if (ticket != null) {
                activeTickets.put(ticket.getTicketId(), ticket);
                System.out.println("Vehicle " + vehicle.getLicensePlate() + " parked at spot " + ticket.getSpot().getId()
                        + " on floor " + floor.getFloorNumber() + ". Ticket: " + ticket.getTicketId());
                return ticket;
            }
        }
        System.out.println("No available spot for vehicle: " + vehicle.getLicensePlate());
        return null;
    }

    public double unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket == null) throw new IllegalArgumentException("Invalid ticket: " + ticketId);
        ticket.markExit();
        ticket.getSpot().unpark();
        double price = pricingStrategy.calculatePrice(ticket);
        System.out.println("Vehicle " + ticket.getVehicle().getLicensePlate() + " exited. Charge: $" + price);
        return price;
    }

    /** Capacity report: total/free/occupied per floor and spot type. */
    public void showAvailability() {
        System.out.println("\n--- " + name + " capacity ---");
        for (ParkingFloor floor : floors) {
            Map<ParkingSpotType, long[]> byType = new EnumMap<>(ParkingSpotType.class);
            for (ParkingSpotType t : ParkingSpotType.values()) byType.put(t, new long[2]); // [free, total]
            for (ParkingSpot s : floor.getSpots()) {
                long[] counts = byType.get(s.getType());
                counts[1]++;
                if (s.isAvailable()) counts[0]++;
            }
            StringBuilder sb = new StringBuilder("Floor ").append(floor.getFloorNumber()).append(": ");
            byType.forEach((t, counts) ->
                    sb.append(t).append("=").append(counts[0]).append("/").append(counts[1]).append("  "));
            System.out.println(sb);
        }
    }

    private String newTicketId() { return "T-" + ticketCounter.incrementAndGet(); }

    public String getName() { return name; }
    public List<ParkingFloor> getFloors() { return floors; }
}
