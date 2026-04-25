package lld.carrental;

public enum VehicleType {
    SEDAN(50.0), SUV(80.0), LUXURY(150.0), VAN(100.0);

    private final double dailyRate;
    VehicleType(double dailyRate) { this.dailyRate = dailyRate; }
    public double getDailyRate() { return dailyRate; }
}
