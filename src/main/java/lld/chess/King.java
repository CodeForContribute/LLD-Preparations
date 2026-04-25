package lld.chess;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {
    public King(Color color) { super(color); }

    @Override
    public List<Position> getValidMoves(Position from, Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] dirs = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        for (int[] d : dirs) {
            Position pos = new Position(from.row() + d[0], from.col() + d[1]);
            if (isValidTarget(pos, board)) moves.add(pos);
        }
        return moves;
    }

    @Override public String getSymbol() { return color == Color.WHITE ? "K" : "k"; }
}
