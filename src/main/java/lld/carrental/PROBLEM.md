# Design a Car Rental System

## Interviewer Prompt

> "Design a car rental system like Hertz or Enterprise. Users can search for available vehicles by type and date range, make a reservation, pick up the vehicle, and return it. Different vehicle types have different daily rates. How would you design this?"

## Requirements to Clarify

1. **Vehicle types**: Sedan, SUV, Van, Luxury - different rates?
2. **Availability**: How to check if a vehicle is available for given dates?
3. **Reservation**: Can user reserve for future dates?
4. **Pricing**: Daily rate? Hourly? Insurance add-ons?
5. **Pickup/Return**: Same location? Different locations?
6. **Late return**: Penalties?
7. **Cancellation**: Cancellation policy? Refunds?

## Key Design Decisions

- How do you check **availability** for a date range efficiently?
- How do you model **reservation states**? (Reserved -> Active -> Completed -> Cancelled)
- How do you calculate **total cost** based on duration and vehicle type?
- How do you handle **overlapping reservations**?

## Patterns to Consider

- **Strategy** - pricing strategies
- **Factory** - creating different vehicle types

## Difficulty: Medium | Companies: Uber, Lyft, Amazon

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
