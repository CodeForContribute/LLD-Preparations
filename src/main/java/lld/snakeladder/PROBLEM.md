# Design Snake and Ladder Game

## Interviewer Prompt

> "Design a Snake and Ladder board game. Multiple players take turns rolling a dice. If a player lands on the bottom of a ladder, they climb up. If they land on a snake's head, they slide down. First player to reach or cross position 100 wins. How would you design this?"

## Requirements to Clarify

1. **Players**: How many? 2-4? Configurable?
2. **Board size**: Always 10x10 (100 squares)?
3. **Dice**: One die (1-6)? Two dice?
4. **Snakes/Ladders**: Randomly placed? Configurable?
5. **Exact finish**: Must land exactly on 100, or can overshoot?
6. **Chained**: Can a ladder lead to a snake (or vice versa)?
7. **Turn order**: Queue-based? What if someone disconnects?

## Key Design Decisions

- How do you model **snakes and ladders** on the board? (Map of start -> end positions)
- How do you manage **player turns**? (Queue)
- How do you handle **landing on a snake/ladder**?
- How do you determine the **winning condition**?

## Patterns to Consider

- **Factory** - creating board entities (snakes, ladders)
- **Template** - game loop structure

## Difficulty: Easy-Medium | Companies: Amazon, Microsoft, Walmart

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
