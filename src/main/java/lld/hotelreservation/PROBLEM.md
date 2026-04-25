# Design a Hotel Reservation System

## Interviewer Prompt

> "Design a hotel reservation system. The hotel has rooms of different types (Standard, Deluxe, Suite) with different prices. Users can search for available rooms for given dates, make reservations, and cancel them. A room can't be double-booked. How would you design this?"

## Requirements to Clarify

1. **Room types**: Standard, Deluxe, Suite - different prices and amenities?
2. **Availability**: How to check if a room is free for a date range?
3. **Booking**: Reserve specific room or any room of a type?
4. **Cancellation**: Free cancellation? Deadline? Penalties?
5. **Check-in/Check-out**: Times? Early check-in, late checkout?
6. **Pricing**: Weekday vs weekend? Seasonal pricing? Dynamic pricing?
7. **Multiple rooms**: Can a user book multiple rooms in one reservation?

## Key Design Decisions

- How do you check **room availability** for a date range? (Overlap detection)
- How do you prevent **double booking**? (Check overlapping reservations)
- How do you model **date ranges** and detect overlaps?
- How do you search for **available rooms** of a specific type?

## Patterns to Consider

- **Strategy** - pricing strategies (seasonal, dynamic)
- **Observer** - notifications for booking confirmation

## Difficulty: Medium | Companies: Booking.com, Airbnb, Amazon

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
