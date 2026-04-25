package lld.parkinglot;

/**
 * Each entry gate is a thin facade over the parking lot — multiple gates can
 * serve concurrent vehicles; the lot's internal locking prevents double-park.
 */
public class EntryGate {
    private final String gateId;
    private final ParkingLot lot;

    public EntryGate(String gateId, ParkingLot lot) {
        this.gateId = gateId;
        this.lot = lot;
    }

    public Ticket admit(Vehicle vehicle) {
        System.out.print("[Gate " + gateId + "] ");
        return lot.parkVehicle(vehicle);
    }

    public String getGateId() { return gateId; }
}
