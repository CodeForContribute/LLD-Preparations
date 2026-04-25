# Design a Calendar / Meeting Scheduler

## Interviewer Prompt

> "Design a meeting scheduler like Google Calendar. Users have calendars with their existing meetings. Given a set of participants, the system should find available time slots when all participants are free. Users can book meeting rooms too. Meetings shouldn't overlap for any participant. How would you design this?"

## Requirements to Clarify

1. **Participants**: Find time when ALL are free?
2. **Meeting rooms**: Room booking? Room capacity?
3. **Recurring meetings**: Daily, weekly, monthly?
4. **Time zones**: Participants in different time zones?
5. **Conflicts**: What if there's no common free slot?
6. **Duration**: Fixed or flexible meeting duration?
7. **Permissions**: Who can see whose calendar?

## Key Design Decisions

- How do you find **overlapping time slots** efficiently? (Interval intersection)
- How do you check if a **room is available** for a time slot?
- How do you find **common free time** across multiple calendars?
- How do you prevent **double booking** a room?

## Patterns to Consider

- **Strategy** - different scheduling algorithms (first available, optimal)

## Difficulty: Medium-Hard | Companies: Google, Microsoft, Meta

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
