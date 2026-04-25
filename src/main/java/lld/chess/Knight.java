package lld.chess;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    public Knight(Color color) { super(color); }

    @Override
    public List<Position> getValidMoves(Position from, Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] jumps = {{-2,-1},{-2,1},{-1,-2},{-1,2},{1,-2},{1,2},{2,-1},{2,1}};
        for (int[] j : jumps) {
            Position pos = new Position(from.row() + j[0], from.col() + j[1]);
            if (isValidTarget(pos, board)) moves.add(pos);
        }
        return moves;
    }

    @Override public String getSymbol() { return color == Color.WHITE ? "N" : "n"; }
}
