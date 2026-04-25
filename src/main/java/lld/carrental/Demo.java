package lld.carrental;

import java.time.LocalDate;
import java.util.List;

/**
 * CAR RENTAL SYSTEM - Asked by: Uber, Lyft, Amazon
 *
 * APPROACH:
 * 1. Fleet of vehicles with types (Sedan, SUV, Luxury, Van) and daily rates
 * 2. Search available vehicles by type
 * 3. Reservation: reserve vehicle, calculate cost by days, mark unavailable
 * 4. Return: mark vehicle available, complete reservation
 * 5. Cancel: restore vehicle availability
 *
 * KEY DESIGN DECISIONS:
 * - VehicleType enum holds pricing (can be Strategy for dynamic pricing)
 * - Vehicle tracks availability (can extend to location-based availability)
 * - Reservation calculates cost at creation time (immutable pricing)
 * - Service layer handles all business logic and state transitions
 *
 * DESIGN PATTERNS: Strategy (pricing), Factory (vehicle creation)
 */
public class Demo {
    public static void main(String[] args) {
        CarRentalService service = new CarRentalService();
        service.addVehicle(new Vehicle("V1", "Toyota Camry", VehicleType.SEDAN));
        service.addVehicle(new Vehicle("V2", "Honda CR-V", VehicleType.SUV));
        service.addVehicle(new Vehicle("V3", "BMW 7 Series", VehicleType.LUXURY));
        service.addVehicle(new Vehicle("V4", "Toyota Corolla", VehicleType.SEDAN));

        LocalDate today = LocalDate.now();
        List<Vehicle> sedans = service.searchAvailable(VehicleType.SEDAN, today, today.plusDays(3));
        System.out.println("Available sedans for next 3 days: " + sedans.size());

        Reservation r1 = service.makeReservation("C1", "V1", today, today.plusDays(3));
        Reservation r2 = service.makeReservation("C2", "V3", today, today.plusDays(5));

        // V1 is booked now through day 3 — but next week it is still bookable.
        Reservation r3 = service.makeReservation("C3", "V1", today.plusDays(10), today.plusDays(14));
        System.out.println("Next-week reservation on same car: " + r3.getReservationId());

        // Overlapping attempt must fail.
        try {
            service.makeReservation("C4", "V1", today.plusDays(1), today.plusDays(2));
        } catch (IllegalStateException e) {
            System.out.println("Rejected overlapping booking: " + e.getMessage());
        }

        System.out.println("\nAvailable sedans today: "
                + service.searchAvailable(VehicleType.SEDAN, today, today.plusDays(1)).size());

        service.returnVehicle(r1.getReservationId());
        service.cancelReservation(r2.getReservationId());
    }
}
