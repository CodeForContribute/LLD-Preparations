# Design a Vending Machine

## Interviewer Prompt

> "Design a vending machine. The machine displays available products with prices. A user selects a product, inserts money, and the machine dispenses the product and returns change. The machine can be in different states - idle, product selected, money inserted, dispensing. How would you design this?"

## Requirements to Clarify

1. **Products**: Multiple product types with different prices? Quantities tracked?
2. **Payment**: Coins only? Bills? Cards? What denominations?
3. **Change**: How to calculate and return change?
4. **States**: What are the valid states and transitions?
5. **Refund**: Can user cancel after inserting money?
6. **Out of stock**: What happens when a product runs out?
7. **Admin**: Restocking? Collecting money?

## Key Design Decisions

- How do you model **machine states** and valid transitions? (State Pattern)
- How do you track **inventory** per product?
- How do you handle **insufficient money** inserted?
- How do you **calculate change** to return?

## Patterns to Consider

- **State** - machine states (idle, product selected, dispensing)
- **Singleton** - single vending machine instance

## Difficulty: Medium | Companies: Amazon, Google, Samsung

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
