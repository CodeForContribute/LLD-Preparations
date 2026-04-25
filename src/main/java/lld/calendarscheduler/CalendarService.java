package lld.calendarscheduler;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class CalendarService {
    private final Map<String, UserCalendar> userCalendars = new java.util.concurrent.ConcurrentHashMap<>();
    private final List<MeetingRoom> rooms = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final AtomicInteger meetingCounter = new AtomicInteger(0);

    public void addUser(String userId) {
        userCalendars.put(userId, new UserCalendar(userId));
    }

    public void addRoom(MeetingRoom room) { rooms.add(room); }

    public List<MeetingRoom> findAvailableRooms(TimeSlot slot, int requiredCapacity) {
        return rooms.stream()
                .filter(r -> r.getCapacity() >= requiredCapacity && r.isAvailable(slot))
                .collect(Collectors.toList());
    }

    public boolean areAllAvailable(List<String> participantIds, TimeSlot slot) {
        return participantIds.stream()
                .allMatch(id -> userCalendars.containsKey(id) && userCalendars.get(id).isAvailable(slot));
    }

    /** Single combined availability check: returns conflicting ids or empty if free. */
    public List<String> findConflicts(List<String> participantIds, TimeSlot slot) {
        return participantIds.stream()
                .filter(id -> !userCalendars.containsKey(id) || !userCalendars.get(id).isAvailable(slot))
                .collect(Collectors.toList());
    }

    public Meeting scheduleMeeting(String title, TimeSlot slot, List<String> participantIds,
                                    String organizerId) {
        List<String> busy = findConflicts(participantIds, slot);
        if (!busy.isEmpty()) {
            System.out.println("Cannot schedule: " + busy + " are busy during " + slot);
            return null;
        }

        MeetingRoom room = findAvailableRooms(slot, participantIds.size()).stream()
                .findFirst().orElse(null);
        if (room == null) {
            System.out.println("No room available for " + participantIds.size() + " people at " + slot);
            return null;
        }

        String meetingId = "MTG-" + meetingCounter.incrementAndGet();
        Meeting meeting = new Meeting(meetingId, title, slot, participantIds, organizerId, room.getName());

        room.book(meeting);
        for (String pid : participantIds) {
            userCalendars.get(pid).addMeeting(meeting);
        }

        System.out.println("Scheduled: " + meeting);
        return meeting;
    }

    /**
     * Schedule `count` instances of a meeting on a repeating cadence.
     * Returns the instances that were successfully booked (skips conflicts silently).
     */
    public List<Meeting> scheduleRecurring(String title, TimeSlot firstSlot,
                                           List<String> participantIds, String organizerId,
                                           RecurrenceRule rule, int count) {
        List<Meeting> booked = new java.util.ArrayList<>();
        TimeSlot slot = firstSlot;
        for (int i = 0; i < count; i++) {
            Meeting m = scheduleMeeting(title + " (" + (i + 1) + "/" + count + ")",
                    slot, participantIds, organizerId);
            if (m != null) booked.add(m);
            slot = rule.next(slot);
        }
        return booked;
    }

    public void cancelMeeting(String meetingId) {
        // Remove from all user calendars and room bookings
        userCalendars.values().forEach(cal -> cal.removeMeeting(meetingId));
        rooms.forEach(room -> room.cancelMeeting(meetingId));
        System.out.println("Cancelled meeting: " + meetingId);
    }

    public void showUserSchedule(String userId) {
        UserCalendar cal = userCalendars.get(userId);
        System.out.println("\nSchedule for " + userId + ":");
        if (cal.getMeetings().isEmpty()) {
            System.out.println("  (no meetings)");
        } else {
            cal.getMeetings().forEach(m -> System.out.println("  " + m));
        }
    }
}
