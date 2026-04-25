package lld.chess;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {
    public Pawn(Color color) { super(color); }

    @Override
    public List<Position> getValidMoves(Position from, Board board) {
        List<Position> moves = new ArrayList<>();
        int dir = (color == Color.WHITE) ? -1 : 1;
        int startRow = (color == Color.WHITE) ? 6 : 1;

        // Forward one
        Position forward = new Position(from.row() + dir, from.col());
        if (forward.isValid() && board.getPiece(forward) == null) {
            moves.add(forward);
            // Forward two from start
            if (from.row() == startRow) {
                Position forward2 = new Position(from.row() + 2 * dir, from.col());
                if (board.getPiece(forward2) == null) moves.add(forward2);
            }
        }
        // Diagonal captures
        for (int dc : new int[]{-1, 1}) {
            Position diag = new Position(from.row() + dir, from.col() + dc);
            if (diag.isValid() && board.getPiece(diag) != null && board.getPiece(diag).getColor() != color) {
                moves.add(diag);
            }
        }
        return moves;
    }

    @Override public String getSymbol() { return color == Color.WHITE ? "P" : "p"; }
}
