# Design Tic-Tac-Toe

## Interviewer Prompt

> "Design a Tic-Tac-Toe game. Two players take turns placing X and O on a 3x3 grid. The first player to get three in a row (horizontal, vertical, or diagonal) wins. If all cells are filled with no winner, it's a draw. Can you make the board size configurable (NxN)?"

## Requirements to Clarify

1. **Board size**: Fixed 3x3 or configurable NxN?
2. **Win condition**: For NxN, still N-in-a-row?
3. **Players**: Always 2? Human vs Human? Human vs Computer?
4. **AI**: If computer player, what strategy? (Minimax?)
5. **Input validation**: What if player picks an occupied cell?
6. **Game modes**: Single game? Best of 3?

## Key Design Decisions

- How do you **check for a win** efficiently? (O(N) per move, not O(N^2))
- How do you make the board **generic for NxN**?
- How do you model **players and their symbols**?
- How do you handle **invalid moves**?

## Patterns to Consider

- **Strategy** - different AI strategies (random, minimax, heuristic)

## Difficulty: Easy | Companies: Amazon, Google, Meta

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
