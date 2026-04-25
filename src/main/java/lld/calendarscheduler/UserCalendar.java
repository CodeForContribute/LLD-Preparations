package lld.calendarscheduler;

import java.util.ArrayList;
import java.util.List;

public class UserCalendar {
    private final String userId;
    private final List<Meeting> meetings;

    public UserCalendar(String userId) {
        this.userId = userId;
        this.meetings = new ArrayList<>();
    }

    public boolean isAvailable(TimeSlot slot) {
        return meetings.stream().noneMatch(m -> m.getTimeSlot().overlaps(slot));
    }

    public void addMeeting(Meeting meeting) { meetings.add(meeting); }

    public void removeMeeting(String meetingId) {
        meetings.removeIf(m -> m.getId().equals(meetingId));
    }

    public List<Meeting> getMeetings() { return meetings; }
    public String getUserId() { return userId; }
}
