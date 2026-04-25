package lld.moviebooking;

public class Seat {
    private final int row;
    private final int number;
    private final SeatType type;
    private boolean booked;

    public Seat(int row, int number, SeatType type) {
        this.row = row;
        this.number = number;
        this.type = type;
        this.booked = false;
    }

    public synchronized boolean book() {
        if (booked) return false;
        booked = true;
        return true;
    }

    public synchronized void cancel() { booked = false; }
    public boolean isBooked() { return booked; }
    public int getRow() { return row; }
    public int getNumber() { return number; }
    public SeatType getType() { return type; }

    @Override
    public String toString() { return "R" + row + "-S" + number + "(" + type.name().charAt(0) + ")"; }
}
