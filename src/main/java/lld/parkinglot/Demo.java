package lld.parkinglot;

import java.util.ArrayList;
import java.util.List;

/**
 * PARKING LOT SYSTEM - Asked by: Google, Amazon, Microsoft
 *
 * APPROACH:
 * 1. Identify entities: ParkingLot, ParkingFloor, ParkingSpot, Vehicle, Ticket
 * 2. Use Strategy pattern for pricing (hourly, flat rate, etc.)
 * 3. Use Singleton for ParkingLot (one lot per system)
 * 4. Spots have types (Compact, Regular, Large) - vehicles fit based on size
 * 5. Track active tickets in a map for O(1) lookup on exit
 *
 * KEY DESIGN DECISIONS:
 * - ParkingSpot.canFitVehicle() encapsulates fitting logic
 * - PricingStrategy interface allows swapping pricing algorithms
 * - Thread-safe ticket counter with AtomicInteger
 * - Floor-based search: iterate floors, find first available spot
 *
 * DESIGN PATTERNS: Singleton, Strategy, Factory Method
 */
public class Demo {
    public static void main(String[] args) {
        ParkingLot.resetInstance();

        List<ParkingSpot> floor1Spots = new ArrayList<>();
        for (int i = 1; i <= 5; i++) floor1Spots.add(new ParkingSpot(i, ParkingSpotType.COMPACT));
        for (int i = 6; i <= 15; i++) floor1Spots.add(new ParkingSpot(i, ParkingSpotType.REGULAR));
        for (int i = 16; i <= 20; i++) floor1Spots.add(new ParkingSpot(i, ParkingSpotType.LARGE));

        List<ParkingFloor> floors = List.of(new ParkingFloor(1, floor1Spots));
        PricingStrategy pricing = new HourlyPricingStrategy(2.0, 5.0, 10.0);
        ParkingLot lot = ParkingLot.getInstance("Downtown Parking", floors, pricing);

        Vehicle car1 = new Vehicle("ABC-123", VehicleType.CAR);
        Vehicle bike = new Vehicle("BIKE-01", VehicleType.MOTORCYCLE);
        Vehicle truck = new Vehicle("TRUCK-99", VehicleType.TRUCK);

        EntryGate gateA = new EntryGate("A", lot);
        EntryGate gateB = new EntryGate("B", lot);
        ExitGate  exit1 = new ExitGate("1", lot);

        Ticket t1 = gateA.admit(car1);
        Ticket t2 = gateB.admit(bike);
        Ticket t3 = gateA.admit(truck);

        lot.showAvailability();

        if (t1 != null) exit1.release(t1.getTicketId());
        if (t2 != null) exit1.release(t2.getTicketId());
        if (t3 != null) exit1.release(t3.getTicketId());
    }
}
