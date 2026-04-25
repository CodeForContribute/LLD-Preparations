# Design a Food Delivery System

## Interviewer Prompt

> "Design a food delivery system like Uber Eats or DoorDash. Customers browse restaurants and menus, place orders, and a delivery agent picks up and delivers the food. The system should assign the nearest available delivery agent. Orders go through states: placed, preparing, picked up, delivered. How would you design this?"

## Requirements to Clarify

1. **Restaurants**: Multiple restaurants with different menus?
2. **Order flow**: Place -> Restaurant confirms -> Agent assigned -> Pickup -> Deliver?
3. **Agent assignment**: Nearest available? Least busy? Rating-based?
4. **Pricing**: Item prices + delivery fee + taxes?
5. **Real-time tracking**: Customer can see order status?
6. **Ratings**: Rate restaurant? Rate delivery agent?
7. **Concurrency**: Multiple orders being processed simultaneously?

## Key Design Decisions

- How do you **assign a delivery agent**? (Strategy Pattern - nearest, rating-based)
- How do you model the **order lifecycle**? (State machine with OrderStatus)
- How do you track **agent availability**?
- How do you calculate the **total** with item prices + delivery fee?

## Patterns to Consider

- **Strategy** - delivery agent assignment algorithm
- **Observer** - order status update notifications
- **State** - order state transitions

## Difficulty: Hard | Companies: Uber Eats, Swiggy, DoorDash

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
