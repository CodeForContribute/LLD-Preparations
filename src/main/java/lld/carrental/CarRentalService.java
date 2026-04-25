package lld.carrental;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class CarRentalService {
    private final List<Vehicle> fleet = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final Map<String, Reservation> reservations = new java.util.concurrent.ConcurrentHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(0);

    public void addVehicle(Vehicle vehicle) { fleet.add(vehicle); }

    /** Vehicles of the given type with no booking that overlaps [start, end). */
    public List<Vehicle> searchAvailable(VehicleType type, LocalDate start, LocalDate end) {
        return fleet.stream()
                .filter(v -> v.getType() == type && v.isAvailable(start, end))
                .collect(Collectors.toList());
    }

    public synchronized Reservation makeReservation(String customerId, String vehicleId,
                                                    LocalDate start, LocalDate end) {
        Vehicle vehicle = fleet.stream().filter(v -> v.getId().equals(vehicleId))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        if (!vehicle.isAvailable(start, end)) {
            throw new IllegalStateException("Vehicle " + vehicleId + " not available for " + start + " to " + end);
        }

        vehicle.reserve(start, end);
        String resId = "RES-" + counter.incrementAndGet();
        Reservation res = new Reservation(resId, customerId, vehicle, start, end);
        reservations.put(resId, res);
        System.out.println("Reservation " + resId + ": " + vehicle.getModel()
                + " (" + vehicle.getType() + ") for $" + res.getTotalCost());
        return res;
    }

    public void returnVehicle(String reservationId) {
        Reservation res = reservations.get(reservationId);
        if (res == null) throw new IllegalArgumentException("Reservation not found");
        res.getVehicle().release(res.getStartDate(), res.getEndDate());
        res.complete();
        System.out.println("Vehicle returned for " + reservationId + ". Charge: $" + res.getTotalCost());
    }

    public void cancelReservation(String reservationId) {
        Reservation res = reservations.get(reservationId);
        if (res == null) throw new IllegalArgumentException("Reservation not found");
        res.getVehicle().release(res.getStartDate(), res.getEndDate());
        res.cancel();
        System.out.println("Reservation " + reservationId + " cancelled");
    }
}
