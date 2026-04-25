package lld.tictactoe;

import java.util.List;

/**
 * TIC-TAC-TOE - Asked by: Amazon, Google, Meta
 *
 * APPROACH:
 * 1. Board: NxN grid (extensible beyond 3x3), tracks moves
 * 2. O(n) win check per move: check row, column, and both diagonals
 * 3. Players alternate turns via index rotation
 * 4. Game ends on win or board full (draw)
 *
 * KEY DESIGN DECISIONS:
 * - Board.checkWin() is O(n) per move, not O(n^2) full-board scan
 * - Generic N-size board supports larger variants
 * - Player list supports 2+ players (for variants)
 * - Separation: Board (state) vs Game (rules/flow)
 *
 * OPTIMIZATION: Could use row/col/diag counters for O(1) win check
 *
 * DESIGN PATTERNS: Strategy (can add AI player strategy)
 */
public class Demo {
    public static void main(String[] args) {
        Player p1 = new Player("Alice", Symbol.X);
        Player p2 = new Player("Bob", Symbol.O);
        TicTacToeGame game = new TicTacToeGame(3, List.of(p1, p2));

        // Simulate a game where X wins
        game.makeMove(0, 0); // X
        game.makeMove(1, 0); // O
        game.makeMove(0, 1); // X
        game.makeMove(1, 1); // O
        game.makeMove(0, 2); // X wins (top row)

        System.out.println("\n=== Game 2: Draw ===");
        TicTacToeGame game2 = new TicTacToeGame(3, List.of(p1, p2));
        game2.makeMove(0, 0); game2.makeMove(0, 1); game2.makeMove(0, 2);
        game2.makeMove(1, 1); game2.makeMove(1, 0); game2.makeMove(1, 2);
        game2.makeMove(2, 1); game2.makeMove(2, 0); game2.makeMove(2, 2);
    }
}
