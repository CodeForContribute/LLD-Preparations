package lld.calendarscheduler;

import java.util.List;

public class Meeting {
    private final String id;
    private final String title;
    private final TimeSlot timeSlot;
    private final List<String> participants;
    private final String organizer;
    private final String room;

    public Meeting(String id, String title, TimeSlot timeSlot, List<String> participants,
                   String organizer, String room) {
        this.id = id;
        this.title = title;
        this.timeSlot = timeSlot;
        this.participants = participants;
        this.organizer = organizer;
        this.room = room;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public TimeSlot getTimeSlot() { return timeSlot; }
    public List<String> getParticipants() { return participants; }
    public String getOrganizer() { return organizer; }
    public String getRoom() { return room; }

    @Override
    public String toString() {
        return title + " [" + timeSlot + "] Room: " + room + " | " + participants;
    }
}
