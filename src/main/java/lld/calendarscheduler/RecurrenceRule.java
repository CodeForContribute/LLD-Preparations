package lld.calendarscheduler;

/**
 * Minimal recurrence rule — produces the next TimeSlot from a given one.
 * Real calendars use iCalendar RRULE (BYDAY, BYMONTHDAY, etc.); this is
 * the simplest kernel that demonstrates the pattern.
 */
public interface RecurrenceRule {
    TimeSlot next(TimeSlot current);

    static RecurrenceRule daily() {
        return current -> new TimeSlot(
                current.getStart().plusDays(1), current.getEnd().plusDays(1));
    }

    static RecurrenceRule weekly() {
        return current -> new TimeSlot(
                current.getStart().plusWeeks(1), current.getEnd().plusWeeks(1));
    }

    static RecurrenceRule everyNMinutes(int minutes) {
        return current -> new TimeSlot(
                current.getStart().plusMinutes(minutes),
                current.getEnd().plusMinutes(minutes));
    }
}
