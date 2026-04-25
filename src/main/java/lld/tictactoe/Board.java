package lld.tictactoe;

public class Board {
    private final int size;
    private final Symbol[][] grid;
    private int movesCount;

    public Board(int size) {
        this.size = size;
        this.grid = new Symbol[size][size];
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                grid[i][j] = Symbol.EMPTY;
    }

    public boolean makeMove(int row, int col, Symbol symbol) {
        if (row < 0 || row >= size || col < 0 || col >= size || grid[row][col] != Symbol.EMPTY) return false;
        grid[row][col] = symbol;
        movesCount++;
        return true;
    }

    public boolean checkWin(int row, int col, Symbol symbol) {
        // Check row
        boolean win = true;
        for (int j = 0; j < size; j++) if (grid[row][j] != symbol) { win = false; break; }
        if (win) return true;
        // Check column
        win = true;
        for (int i = 0; i < size; i++) if (grid[i][col] != symbol) { win = false; break; }
        if (win) return true;
        // Check diagonal
        if (row == col) {
            win = true;
            for (int i = 0; i < size; i++) if (grid[i][i] != symbol) { win = false; break; }
            if (win) return true;
        }
        // Check anti-diagonal
        if (row + col == size - 1) {
            win = true;
            for (int i = 0; i < size; i++) if (grid[i][size - 1 - i] != symbol) { win = false; break; }
            if (win) return true;
        }
        return false;
    }

    public boolean isFull() { return movesCount == size * size; }

    public void display() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int getSize() { return size; }
}
