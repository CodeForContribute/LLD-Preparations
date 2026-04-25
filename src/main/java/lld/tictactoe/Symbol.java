package lld.tictactoe;

public enum Symbol {
    X, O, EMPTY;

    @Override
    public String toString() {
        return this == EMPTY ? "." : name();
    }
}
