# Design Amazon Locker

## Interviewer Prompt

> "Design an Amazon Locker system. When a package is delivered, it's placed in an available locker of appropriate size. The customer gets an OTP to pick it up. Lockers come in small, medium, and large sizes. A small package can go in any size locker, but a large package can only go in a large locker. Assign the smallest available locker that fits. How would you design this?"

## Requirements to Clarify

1. **Locker sizes**: Small, Medium, Large - how do they map to package sizes?
2. **Assignment**: Smallest locker that fits the package? (Optimal space usage)
3. **OTP**: How long is it valid? What happens after expiry?
4. **Pickup**: Customer enters OTP, locker opens, package collected
5. **Expiry**: Package not picked up in 3 days - what happens? Return to sender?
6. **Multiple locations**: One locker location or many?
7. **Capacity**: What if all lockers of required size are full?

## Key Design Decisions

- How do you find the **smallest available locker** for a given package? (Size ordering + first fit)
- How do you **generate and validate OTPs**?
- How do you model the **locker states**? (Available, Occupied)
- How do you handle **package expiry**?

## Patterns to Consider

- **Strategy** - locker assignment algorithm (smallest fit, random)

## Difficulty: Medium | Companies: Amazon, Google

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
