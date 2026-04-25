# Design a Movie Ticket Booking System

## Interviewer Prompt

> "Design a movie ticket booking system like BookMyShow. Users can browse movies, see available shows and seats, select seats, and book tickets. Multiple users might try to book the same seat at the same time. Different seat types have different prices. How would you design this?"

## Requirements to Clarify

1. **Seat selection**: User picks specific seats? Or just quantity?
2. **Seat types**: Regular, Premium, VIP - different prices?
3. **Concurrency**: Two users select the same seat - who wins?
4. **Booking flow**: Select -> Hold (temporary) -> Pay -> Confirm?
5. **Cancellation**: Can users cancel? Refund policy?
6. **Shows**: Same movie at different times/screens?
7. **Theaters**: Multiple theaters/screens?

## Key Design Decisions

- How do you prevent **double booking** of the same seat? (synchronized/locking)
- How do you model the relationship between **Movie -> Show -> Screen -> Seats**?
- How do you handle **temporary seat holds** that expire?
- How do you implement **different pricing** per seat type?

## Patterns to Consider

- **Observer** - notify users when show is available/sold out
- **Strategy** - pricing strategies per seat type
- **Singleton** - booking service

## Difficulty: Hard | Companies: Amazon, Flipkart, BookMyShow

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
