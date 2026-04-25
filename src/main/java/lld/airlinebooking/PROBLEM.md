# Design an Airline Booking System

## Interviewer Prompt

> "Design an airline booking system. Users can search for flights between cities, view available seats by class (Economy, Business, First), and book tickets. Each flight has a limited number of seats per class. The system generates a boarding pass after booking. How would you design this?"

## Requirements to Clarify

1. **Search**: By origin, destination, date? One-way or round-trip?
2. **Seat classes**: Economy, Business, First - different prices?
3. **Seat selection**: Specific seat or just class?
4. **Booking**: Multiple passengers in one booking?
5. **Boarding pass**: What info? Passenger, flight, seat, gate, boarding time?
6. **Cancellation**: Cancel and refund policy?
7. **Overbooking**: Airlines often overbook - handle this?

## Key Design Decisions

- How do you **search** for available flights?
- How do you **track seat availability** per class per flight?
- How do you build a **boarding pass** with many fields? (Builder Pattern)
- How do you prevent **double booking** of the same seat?

## Patterns to Consider

- **Builder** - constructing boarding passes with many fields
- **Strategy** - pricing strategies (dynamic pricing, class-based)

## Difficulty: Medium | Companies: Amazon, Google, Booking.com

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
