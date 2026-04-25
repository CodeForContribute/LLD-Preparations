package lld.tictactoe;

import java.util.List;

public class TicTacToeGame {
    private final Board board;
    private final List<Player> players;
    private int currentPlayerIndex;
    private boolean gameOver;

    public TicTacToeGame(int boardSize, List<Player> players) {
        this.board = new Board(boardSize);
        this.players = players;
        this.currentPlayerIndex = 0;
        this.gameOver = false;
    }

    public boolean makeMove(int row, int col) {
        if (gameOver) { System.out.println("Game is over!"); return false; }
        Player current = players.get(currentPlayerIndex);

        if (!board.makeMove(row, col, current.getSymbol())) {
            System.out.println("Invalid move! Try again.");
            return false;
        }

        System.out.println(current.getName() + " (" + current.getSymbol() + ") -> (" + row + "," + col + ")");

        if (board.checkWin(row, col, current.getSymbol())) {
            board.display();
            System.out.println(current.getName() + " WINS!");
            gameOver = true;
            return true;
        }

        if (board.isFull()) {
            board.display();
            System.out.println("DRAW!");
            gameOver = true;
            return true;
        }

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return true;
    }

    public Board getBoard() { return board; }
    public boolean isGameOver() { return gameOver; }
}
