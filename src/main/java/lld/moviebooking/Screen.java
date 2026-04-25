package lld.moviebooking;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Screen {
    private final int screenNumber;
    private final List<Seat> seats;

    public Screen(int screenNumber, int regularRows, int premiumRows, int vipRows, int seatsPerRow) {
        this.screenNumber = screenNumber;
        this.seats = new ArrayList<>();
        int row = 1;
        for (int i = 0; i < regularRows; i++, row++)
            for (int s = 1; s <= seatsPerRow; s++) seats.add(new Seat(row, s, SeatType.REGULAR));
        for (int i = 0; i < premiumRows; i++, row++)
            for (int s = 1; s <= seatsPerRow; s++) seats.add(new Seat(row, s, SeatType.PREMIUM));
        for (int i = 0; i < vipRows; i++, row++)
            for (int s = 1; s <= seatsPerRow; s++) seats.add(new Seat(row, s, SeatType.VIP));
    }

    public List<Seat> getAvailableSeats() {
        return seats.stream().filter(s -> !s.isBooked()).collect(Collectors.toList());
    }

    public int getScreenNumber() { return screenNumber; }
    public List<Seat> getSeats() { return seats; }
}
