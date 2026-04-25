# Strategy Pattern

## What Is It?
Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
The client code works with the strategy through an interface, not a concrete implementation.

## When To Use In LLD Interviews
- Multiple ways to do the SAME thing (sort, pay, price, search, assign, validate)
- You hear "different types of..." or "multiple algorithms for..."
- You want to swap behavior at runtime without changing client code

## Real Interview Use Cases
| LLD Problem         | Strategy For            | Strategies                           |
|---------------------|-------------------------|--------------------------------------|
| Parking Lot         | Pricing                 | Hourly, Flat, Dynamic                |
| Splitwise           | Expense Split           | Equal, Exact, Percentage             |
| Online Shopping     | Payment                 | CreditCard, UPI, Wallet              |
| Rate Limiter        | Algorithm               | Token Bucket, Sliding Window, Fixed  |
| Elevator            | Elevator Selection      | Nearest, LeastBusy, ZoneBased        |
| Food Delivery       | Agent Assignment        | FirstAvailable, Nearest, RoundRobin  |
| Notification        | Channel Selection       | Email, SMS, Push                     |

## Key Principle
> "Program to an interface, not an implementation."

## Structure
```
[Context] ---> [Strategy Interface]
                   ^        ^
                   |        |
          [ConcreteA]   [ConcreteB]
```
