package lld.chess;

public class Board {
    private final Piece[][] grid = new Piece[8][8];

    public Board() { setupInitialPosition(); }

    private void setupInitialPosition() {
        // Black pieces (row 0)
        grid[0] = new Piece[]{new Rook(Color.BLACK), new Knight(Color.BLACK), new Bishop(Color.BLACK),
                new Queen(Color.BLACK), new King(Color.BLACK), new Bishop(Color.BLACK),
                new Knight(Color.BLACK), new Rook(Color.BLACK)};
        for (int i = 0; i < 8; i++) grid[1][i] = new Pawn(Color.BLACK);
        // White pieces (row 7)
        grid[7] = new Piece[]{new Rook(Color.WHITE), new Knight(Color.WHITE), new Bishop(Color.WHITE),
                new Queen(Color.WHITE), new King(Color.WHITE), new Bishop(Color.WHITE),
                new Knight(Color.WHITE), new Rook(Color.WHITE)};
        for (int i = 0; i < 8; i++) grid[6][i] = new Pawn(Color.WHITE);
    }

    public Piece getPiece(Position pos) { return grid[pos.row()][pos.col()]; }

    public void movePiece(Position from, Position to) {
        grid[to.row()][to.col()] = grid[from.row()][from.col()];
        grid[from.row()][from.col()] = null;
    }

    public void display() {
        System.out.println("  a b c d e f g h");
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " ");
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                System.out.print((p == null ? "." : p.getSymbol()) + " ");
            }
            System.out.println((8 - r));
        }
        System.out.println("  a b c d e f g h");
    }
}
