package lld.airlinebooking;

public class Seat {
    private final String seatNumber;
    private final SeatClass seatClass;
    private boolean booked;

    public Seat(String seatNumber, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
        this.booked = false;
    }

    public synchronized boolean book() {
        if (booked) return false;
        booked = true;
        return true;
    }

    public void cancel() { booked = false; }
    public boolean isBooked() { return booked; }
    public String getSeatNumber() { return seatNumber; }
    public SeatClass getSeatClass() { return seatClass; }
}
