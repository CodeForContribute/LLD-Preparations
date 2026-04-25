package lld.chess;

import java.util.ArrayList;
import java.util.List;

public class Rook extends Piece {
    public Rook(Color color) { super(color); }

    @Override
    public List<Position> getValidMoves(Position from, Board board) {
        List<Position> moves = new ArrayList<>();
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        for (int[] d : dirs) addMovesInDirection(from, board, d[0], d[1], moves);
        return moves;
    }

    @Override public String getSymbol() { return color == Color.WHITE ? "R" : "r"; }
}
