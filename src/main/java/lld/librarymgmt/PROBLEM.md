# Design a Library Management System

## Interviewer Prompt

> "Design a library management system. Members can search for books, borrow them, and return them. Each book can have multiple copies. A member has a limit on how many books they can borrow at once. The system should track who has which book and send notifications when books are due. How would you design this?"

## Requirements to Clarify

1. **Search**: By title? Author? ISBN? Category?
2. **Borrow limits**: How many books per member? (e.g., 5)
3. **Due dates**: How long can a member keep a book? Late fees?
4. **Multiple copies**: Same book title can have N copies - how to track?
5. **Reservations**: Can a member reserve a book that's currently borrowed?
6. **Notifications**: Email? SMS? When does notification trigger?

## Key Design Decisions

- How do you **search** efficiently with different criteria? (Strategy Pattern)
- How do you track **individual copies** vs the book title?
- How do you model the **borrowing transaction**? (BorrowRecord)
- How do you send **notifications** without tight coupling? (Observer Pattern)

## Patterns to Consider

- **Strategy** - different search algorithms (by title, author, ISBN)
- **Observer** - notifications for due dates, availability
- **Decorator** - adding features to basic membership

## Difficulty: Medium | Companies: Amazon, Google

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
