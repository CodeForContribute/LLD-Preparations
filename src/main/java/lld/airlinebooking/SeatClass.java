package lld.airlinebooking;

public enum SeatClass {
    ECONOMY(200.0), BUSINESS(600.0), FIRST(1200.0);

    private final double basePrice;
    SeatClass(double basePrice) { this.basePrice = basePrice; }
    public double getBasePrice() { return basePrice; }
}
