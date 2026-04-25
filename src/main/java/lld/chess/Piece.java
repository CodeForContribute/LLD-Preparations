package lld.chess;

import java.util.List;

public abstract class Piece {
    protected final Color color;

    protected Piece(Color color) { this.color = color; }

    public Color getColor() { return color; }

    public abstract List<Position> getValidMoves(Position from, Board board);
    public abstract String getSymbol();

    protected boolean isValidTarget(Position pos, Board board) {
        if (!pos.isValid()) return false;
        Piece target = board.getPiece(pos);
        return target == null || target.getColor() != this.color;
    }

    protected void addMovesInDirection(Position from, Board board, int dRow, int dCol, List<Position> moves) {
        int r = from.row() + dRow, c = from.col() + dCol;
        while (r >= 0 && r < 8 && c >= 0 && c < 8) {
            Position pos = new Position(r, c);
            if (board.getPiece(pos) == null) {
                moves.add(pos);
            } else {
                if (board.getPiece(pos).getColor() != this.color) moves.add(pos);
                break;
            }
            r += dRow; c += dCol;
        }
    }
}
