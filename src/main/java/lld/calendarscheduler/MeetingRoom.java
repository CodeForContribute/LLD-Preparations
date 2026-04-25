package lld.calendarscheduler;

import java.util.ArrayList;
import java.util.List;

public class MeetingRoom {
    private final String name;
    private final int capacity;
    private final List<Meeting> bookings;

    public MeetingRoom(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.bookings = new ArrayList<>();
    }

    public boolean isAvailable(TimeSlot slot) {
        return bookings.stream().noneMatch(m -> m.getTimeSlot().overlaps(slot));
    }

    public void book(Meeting meeting) { bookings.add(meeting); }

    public void cancelMeeting(String meetingId) {
        bookings.removeIf(m -> m.getId().equals(meetingId));
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public List<Meeting> getBookings() { return bookings; }
}
