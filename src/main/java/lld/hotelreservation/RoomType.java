package lld.hotelreservation;

public enum RoomType {
    SINGLE(100.0), DOUBLE(150.0), SUITE(300.0), DELUXE(250.0);

    private final double pricePerNight;
    RoomType(double price) { this.pricePerNight = price; }
    public double getPricePerNight() { return pricePerNight; }
}
