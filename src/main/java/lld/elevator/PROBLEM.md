# Design an Elevator System

## Interviewer Prompt

> "Design an elevator system for a building. The building has multiple floors and multiple elevators. When a person presses a button on a floor (up or down), the system should dispatch the best elevator. Each elevator moves between floors, picks up passengers, and drops them off. How would you design this?"

## Requirements to Clarify

1. **How many elevators?** Fixed number configured at start?
2. **Scheduling algorithm**: Nearest elevator? SCAN (like disk scheduling)? LOOK?
3. **Direction priority**: Should an elevator going UP pick up someone going UP on the way?
4. **Capacity**: Max passengers per elevator?
5. **Priority floors**: Lobby gets more traffic - special handling?
6. **Emergency**: Fire mode? Maintenance mode?

## Key Design Decisions

- How does the **dispatcher** choose which elevator to send? (Strategy Pattern)
- How does an elevator decide its **next stop**? (SCAN algorithm with TreeSet)
- How do you model elevator **state**? (IDLE, MOVING_UP, MOVING_DOWN)
- How do you handle **concurrent requests** from multiple floors?

## Patterns to Consider

- **Strategy** - elevator dispatching algorithm (nearest, zone-based)
- **Observer** - notify when elevator arrives at floor
- **State** - elevator states (idle, moving up, moving down)

## Difficulty: Hard | Companies: Google, Microsoft, Uber

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
