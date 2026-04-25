# Design an ATM Machine

## Interviewer Prompt

> "Design an ATM machine. A user inserts their card, enters a PIN, and can check balance, deposit money, or withdraw cash. The ATM has limited cash in different denominations. It should dispense the minimum number of notes. How would you design this system?"

## Requirements to Clarify

1. **Authentication**: Card + PIN verification against a bank?
2. **Operations**: Balance inquiry, cash withdrawal, deposit - anything else?
3. **Denominations**: What notes does the ATM hold? (2000, 500, 200, 100)
4. **Dispensing logic**: Greedy (largest denomination first)?
5. **Limits**: Daily withdrawal limit? Per-transaction limit?
6. **Error handling**: Wrong PIN? Insufficient funds? ATM out of cash?
7. **State management**: What states can the ATM be in?

## Key Design Decisions

- How do you model the **ATM states**? (Idle -> Card Inserted -> Authenticated -> Dispensing) - **State Pattern**
- How do you **dispense cash** using minimum notes? (Chain of Responsibility)
- How do you **validate** the card and PIN against a bank?
- What happens if the ATM **runs out** of a denomination mid-transaction?

## Patterns to Consider

- **State** - ATM states (idle, card inserted, authenticated, dispensing)
- **Chain of Responsibility** - cash dispensing (2000 -> 500 -> 200 -> 100)

## Difficulty: Medium | Companies: Goldman Sachs, Morgan Stanley, JP Morgan

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
