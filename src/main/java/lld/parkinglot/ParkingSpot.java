package lld.parkinglot;

public class ParkingSpot {
    private final int id;
    private final ParkingSpotType type;
    private Vehicle parkedVehicle;

    public ParkingSpot(int id, ParkingSpotType type) {
        this.id = id;
        this.type = type;
    }

    public boolean isAvailable() { return parkedVehicle == null; }

    public boolean fitsType(VehicleType type) {
        return switch (type) {
            case MOTORCYCLE -> true;
            case CAR -> this.type == ParkingSpotType.REGULAR || this.type == ParkingSpotType.LARGE;
            case TRUCK -> this.type == ParkingSpotType.LARGE;
        };
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return isAvailable() && fitsType(vehicle.getType());
    }

    /** Atomic claim: returns true only if the caller won the race to park here. */
    public synchronized boolean tryPark(Vehicle vehicle) {
        if (!canFitVehicle(vehicle)) return false;
        this.parkedVehicle = vehicle;
        return true;
    }

    public synchronized Vehicle unpark() {
        Vehicle v = parkedVehicle;
        parkedVehicle = null;
        return v;
    }

    public int getId() { return id; }
    public ParkingSpotType getType() { return type; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
}
