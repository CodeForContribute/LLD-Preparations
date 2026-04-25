package lld.chess;

import java.util.List;

public class Game {
    private final Board board;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Color currentTurn;
    private boolean gameOver;

    public Game(Player white, Player black) {
        this.board = new Board();
        this.whitePlayer = white;
        this.blackPlayer = black;
        this.currentTurn = Color.WHITE;
        this.gameOver = false;
    }

    public boolean makeMove(Position from, Position to) {
        if (gameOver) { System.out.println("Game is over!"); return false; }
        Piece piece = board.getPiece(from);
        if (piece == null || piece.getColor() != currentTurn) {
            System.out.println("Invalid: no piece or wrong turn");
            return false;
        }
        List<Position> validMoves = piece.getValidMoves(from, board);
        if (!validMoves.contains(to)) {
            System.out.println("Invalid move for " + piece.getSymbol());
            return false;
        }
        Piece captured = board.getPiece(to);
        if (captured instanceof King) {
            gameOver = true;
            String winner = currentTurn == Color.WHITE ? whitePlayer.getName() : blackPlayer.getName();
            System.out.println("CHECKMATE! " + winner + " wins!");
        }
        board.movePiece(from, to);
        System.out.println(piece.getSymbol() + " moves from (" + from.row() + "," + from.col()
                + ") to (" + to.row() + "," + to.col() + ")"
                + (captured != null ? " captures " + captured.getSymbol() : ""));
        currentTurn = (currentTurn == Color.WHITE) ? Color.BLACK : Color.WHITE;
        return true;
    }

    public Board getBoard() { return board; }
    public boolean isGameOver() { return gameOver; }
}
