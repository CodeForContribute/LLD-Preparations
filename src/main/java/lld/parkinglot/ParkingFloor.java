package lld.parkinglot;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>(spots);
    }

    /**
     * Walks spots and claims the first one atomically. Returns null if none claimed.
     * Resolves the TOCTOU race between find-and-park.
     */
    Ticket tryParkOnFloor(Vehicle vehicle, Supplier<String> ticketIdSupplier) {
        for (ParkingSpot spot : spots) {
            if (spot.fitsType(vehicle.getType()) && spot.tryPark(vehicle)) {
                return new Ticket(ticketIdSupplier.get(), vehicle, spot);
            }
        }
        return null;
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return spots; }
}
