package lld.carrental;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private final String reservationId;
    private final String customerId;
    private final Vehicle vehicle;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final double totalCost;
    private ReservationStatus status;

    public Reservation(String reservationId, String customerId, Vehicle vehicle,
                       LocalDate startDate, LocalDate endDate) {
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        long days = Math.max(1, ChronoUnit.DAYS.between(startDate, endDate));
        this.totalCost = days * vehicle.getType().getDailyRate();
        this.status = ReservationStatus.ACTIVE;
    }

    public void complete() { status = ReservationStatus.COMPLETED; }
    public void cancel() { status = ReservationStatus.CANCELLED; }

    public String getReservationId() { return reservationId; }
    public Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public double getTotalCost() { return totalCost; }
    public ReservationStatus getStatus() { return status; }
}
