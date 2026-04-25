package lld.chess;

/**
 * CHESS GAME - Asked by: Microsoft, Amazon, Goldman Sachs
 *
 * APPROACH:
 * 1. Model pieces with abstract Piece class, each subclass defines getValidMoves()
 * 2. Board is 8x8 grid of Piece references (null = empty)
 * 3. Game manages turn logic, move validation, and win detection
 * 4. Position is a record (immutable) with row/col and validation
 *
 * KEY DESIGN DECISIONS:
 * - Abstract Piece with polymorphic getValidMoves() - each piece knows its own movement rules
 * - Sliding pieces (Rook, Bishop, Queen) share addMovesInDirection() helper
 * - Board.movePiece() is low-level; Game.makeMove() adds validation layer
 * - King capture = game over (simplified from full check/checkmate detection)
 *
 * DESIGN PATTERNS: Strategy (piece movement), Template Method (sliding pieces)
 * EXTENSIBILITY: Add castling, en passant, check detection, move history (Command pattern)
 */
public class Demo {
    public static void main(String[] args) {
        Player white = new Player("Alice", Color.WHITE);
        Player black = new Player("Bob", Color.BLACK);
        Game game = new Game(white, black);

        System.out.println("=== Initial Board ===");
        game.getBoard().display();

        // Simulate a few moves
        game.makeMove(new Position(6, 4), new Position(4, 4)); // White: e2 -> e4
        game.makeMove(new Position(1, 4), new Position(3, 4)); // Black: e7 -> e5
        game.makeMove(new Position(7, 3), new Position(3, 7)); // White: Queen d1 -> h5
        game.makeMove(new Position(1, 1), new Position(2, 1)); // Black: b7 -> b6

        System.out.println("\n=== Board after moves ===");
        game.getBoard().display();
    }
}
