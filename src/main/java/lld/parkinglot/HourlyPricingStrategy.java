package lld.parkinglot;

import java.time.Duration;

public class HourlyPricingStrategy implements PricingStrategy {
    private final double motorcycleRate;
    private final double carRate;
    private final double truckRate;

    public HourlyPricingStrategy(double motorcycleRate, double carRate, double truckRate) {
        this.motorcycleRate = motorcycleRate;
        this.carRate = carRate;
        this.truckRate = truckRate;
    }

    @Override
    public double calculatePrice(Ticket ticket) {
        long hours = Math.max(1, Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toHours());
        double rate = switch (ticket.getVehicle().getType()) {
            case MOTORCYCLE -> motorcycleRate;
            case CAR -> carRate;
            case TRUCK -> truckRate;
        };
        return hours * rate;
    }
}
