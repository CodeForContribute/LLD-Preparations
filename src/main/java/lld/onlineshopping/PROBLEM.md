# Design an Online Shopping System

## Interviewer Prompt

> "Design an online shopping system like Amazon. Users can browse products, add them to a cart, choose a payment method, and place orders. Products have limited stock. Multiple users might try to buy the last item simultaneously. How would you design this?"

## Requirements to Clarify

1. **Product catalog**: Categories? Search? Filtering?
2. **Cart**: Persistent or session-based? Cart expiry?
3. **Inventory**: How to handle concurrent purchases of last item?
4. **Payment**: Multiple payment methods? (Credit card, UPI, wallet)
5. **Order states**: Placed -> Confirmed -> Shipped -> Delivered?
6. **Pricing**: Discounts? Coupons? Tax calculation?
7. **Users**: Guest checkout? User accounts?

## Key Design Decisions

- How do you prevent **overselling**? (synchronized stock decrement)
- How do you support **multiple payment methods**? (Strategy Pattern)
- How do you model the **order lifecycle**? (State/Status enum)
- How do you calculate **cart total** with possible discounts?

## Patterns to Consider

- **Strategy** - payment methods
- **Factory** - creating different payment processors
- **Observer** - order status notifications

## Difficulty: Medium | Companies: Amazon, Flipkart, Walmart

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
