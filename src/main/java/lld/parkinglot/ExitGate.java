package lld.parkinglot;

public class ExitGate {
    private final String gateId;
    private final ParkingLot lot;

    public ExitGate(String gateId, ParkingLot lot) {
        this.gateId = gateId;
        this.lot = lot;
    }

    public double release(String ticketId) {
        System.out.print("[Gate " + gateId + "] ");
        return lot.unparkVehicle(ticketId);
    }

    public String getGateId() { return gateId; }
}
