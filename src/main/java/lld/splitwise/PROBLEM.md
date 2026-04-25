# Design Splitwise

## Interviewer Prompt

> "Design a simplified version of Splitwise. Users can create expenses and split them with other users. Splits can be equal, exact amounts, or by percentage. The system should track who owes whom and how much, and simplify debts where possible. How would you design this?"

## Requirements to Clarify

1. **Split types**: Equal? Exact amounts? Percentage? Shares?
2. **Groups**: Can users form groups? Or just ad-hoc splits?
3. **Balances**: Pairwise (A owes B $10) or simplified (net balances)?
4. **Debt simplification**: If A owes B $10 and B owes A $5, show net $5?
5. **Currency**: Single currency or multi-currency?
6. **Settlement**: How do users mark debts as paid?
7. **History**: Track all past expenses?

## Key Design Decisions

- How do you model **different split strategies**? (Strategy Pattern)
- How do you track **pairwise balances** efficiently? (Map<UserId, Map<UserId, Double>>)
- How do you **simplify debts** across a group?
- How do you ensure split amounts **add up** to the total?

## Patterns to Consider

- **Strategy** - different split algorithms (equal, exact, percentage)
- **Observer** - notify users when new expense is added

## Difficulty: Medium-Hard | Companies: Google, Uber, Flipkart

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
