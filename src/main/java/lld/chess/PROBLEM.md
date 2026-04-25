# Design a Chess Game

## Interviewer Prompt

> "Design a chess game for two players. The board is 8x8, each player has 16 pieces with different movement rules. Players take turns. The game should validate moves, detect check and checkmate, and handle special moves. How would you design the classes for this?"

## Requirements to Clarify

1. **Move validation**: Each piece has different valid moves - how to model?
2. **Special moves**: Castling? En passant? Pawn promotion? (Clarify scope)
3. **Check/Checkmate**: How to detect if king is in check? Checkmate?
4. **Turn management**: How to enforce alternating turns?
5. **Game end**: Checkmate, stalemate, resignation, draw?
6. **Undo**: Should moves be undoable?

## Key Design Decisions

- How do you model **different piece movement rules**? (Polymorphism - each Piece subclass has getValidMoves())
- How do you represent the **board**? (2D array of Piece references)
- How do you validate a **move doesn't leave your king in check**?
- How do you handle **piece capture**?

## Patterns to Consider

- **Strategy** - different movement rules per piece (or use polymorphism)
- **Command** - moves as objects (enables undo)
- **Observer** - notify when check/checkmate occurs

## Difficulty: Hard | Companies: Microsoft, Amazon, Goldman Sachs

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
