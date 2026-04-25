package lld.calendarscheduler;

import java.time.LocalDateTime;
import java.util.List;

/**
 * CALENDAR / MEETING SCHEDULER - Asked by: Google, Microsoft, Meta
 *
 * APPROACH:
 * 1. Entities: UserCalendar (per user), MeetingRoom, Meeting, TimeSlot
 * 2. TimeSlot.overlaps() is the core logic - detects scheduling conflicts
 * 3. To schedule: check all participants are free + find available room
 * 4. CalendarService orchestrates conflict checking and room allocation
 *
 * KEY DESIGN DECISIONS:
 * - TimeSlot overlap: start1 < end2 AND start2 < end1 (standard interval overlap)
 * - UserCalendar maintains per-user meeting list for O(n) availability check
 * - Room auto-selection: first available room with sufficient capacity
 * - Cancel removes from all user calendars and room bookings
 * - Separation: TimeSlot (math) vs Meeting (business) vs Service (orchestration)
 *
 * OPTIMIZATION: Use interval tree for O(log n) overlap queries on busy calendars
 *
 * DESIGN PATTERNS: Strategy (room selection), Observer (meeting invites/notifications)
 */
public class Demo {
    public static void main(String[] args) {
        CalendarService service = new CalendarService();
        service.addUser("alice");
        service.addUser("bob");
        service.addUser("charlie");

        service.addRoom(new MeetingRoom("Room-A", 5));
        service.addRoom(new MeetingRoom("Room-B", 10));
        service.addRoom(new MeetingRoom("Room-C", 3));

        LocalDateTime today = LocalDateTime.now().withHour(9).withMinute(0).withSecond(0).withNano(0);

        // Meeting 1: 9:00-10:00
        Meeting m1 = service.scheduleMeeting("Sprint Planning",
                new TimeSlot(today, today.plusHours(1)),
                List.of("alice", "bob", "charlie"), "alice");

        // Meeting 2: 9:30-10:30 (alice is busy!)
        Meeting m2 = service.scheduleMeeting("Design Review",
                new TimeSlot(today.plusMinutes(30), today.plusMinutes(90)),
                List.of("alice", "bob"), "bob");

        // Meeting 3: 10:00-11:00 (no conflict)
        Meeting m3 = service.scheduleMeeting("1:1 with Bob",
                new TimeSlot(today.plusHours(1), today.plusHours(2)),
                List.of("alice", "bob"), "alice");

        service.showUserSchedule("alice");
        service.showUserSchedule("bob");

        // Cancel meeting 1
        if (m1 != null) {
            service.cancelMeeting(m1.getId());
            service.showUserSchedule("alice");
        }

        // Recurring meeting demo: daily standup for 5 days starting tomorrow at 11:00.
        LocalDateTime tomorrow = today.plusDays(1).withHour(11).withMinute(0);
        service.scheduleRecurring("Daily standup",
                new TimeSlot(tomorrow, tomorrow.plusMinutes(15)),
                List.of("alice", "bob", "charlie"), "alice",
                RecurrenceRule.daily(), 5);
        service.showUserSchedule("alice");
    }
}
