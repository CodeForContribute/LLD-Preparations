# Design a Stock Exchange / Order Matching Engine

## Interviewer Prompt

> "Design a stock exchange order matching engine. Users can place buy and sell orders for stocks at specific prices. The system should match buy and sell orders - a buy order matches with a sell order when the buy price >= sell price. Orders are matched by price-time priority: best price first, and for the same price, earlier orders first. How would you design this?"

## Requirements to Clarify

1. **Order types**: Limit orders only? Market orders?
2. **Matching**: Price-time priority? (Best price, then earliest order)
3. **Partial fills**: If buy for 100 shares but only 50 available at that price?
4. **Multiple stocks**: Separate order book per stock?
5. **Cancel**: Can users cancel pending orders?
6. **Trade execution**: What happens when orders match? (Trade created)
7. **Real-time**: How fast must matching be?

## Key Design Decisions

- What **data structure** for the order book? (Two PriorityQueues - buy and sell)
- How do you define **price-time priority**? (Comparable with price + timestamp)
- Buy queue: **highest price first** (max-heap on price)
- Sell queue: **lowest price first** (min-heap on price)
- How do you handle **partial fills**?
- How do you record **executed trades**?

## The Matching Algorithm

```
While (best_buy_price >= best_sell_price):
    match them, create a trade
    reduce quantities
    remove fully filled orders
```

## Difficulty: Hard | Companies: Goldman Sachs, Morgan Stanley, DE Shaw, Tower Research

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
