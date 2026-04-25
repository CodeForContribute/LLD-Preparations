# Design a Parking Lot System

## Interviewer Prompt

> "Design a parking lot system. The parking lot has multiple floors, and each floor has parking spots of different sizes - for motorcycles, cars, and buses. A vehicle comes in, gets assigned a spot, parks, and later leaves and pays based on how long they stayed. How would you design this?"

## Requirements to Clarify (ask these in an interview!)

1. **Vehicle types**: What kinds of vehicles? (Motorcycle, Car, Bus)
2. **Spot sizes**: Can a motorcycle park in a car spot? Can a car park in a bus spot?
3. **Multiple floors**: How do we decide which floor/spot to assign?
4. **Pricing**: Hourly? Flat rate? Different rates per vehicle type?
5. **Entry/Exit**: Multiple entry/exit points? Ticket-based?
6. **Capacity**: What happens when the lot is full?
7. **Concurrency**: Multiple vehicles entering/exiting simultaneously?

## Key Design Decisions (think about these before looking at code)

- How do you **find an available spot** efficiently?
- How do you handle **different pricing strategies**? (Strategy Pattern)
- Should the ParkingLot be a **Singleton**?
- How do you **assign the right spot size** to the right vehicle?
- How do you **track time** for billing?

## Patterns to Consider

- **Strategy** - for pricing (hourly, flat, premium)
- **Singleton** - parking lot is a single system
- **Factory** - creating different vehicle/spot types

## Difficulty: Medium | Companies: Google, Amazon, Microsoft

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
