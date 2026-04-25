package lld.snakeladder;

import java.util.LinkedList;
import java.util.Queue;

public class SnakeLadderGame {
    private final GameBoard board;
    private final Dice dice;
    private final Queue<Player> players;

    public SnakeLadderGame(GameBoard board, Dice dice) {
        this.board = board;
        this.dice = dice;
        this.players = new LinkedList<>();
    }

    public void addPlayer(Player player) { players.add(player); }

    /** Safety cap: real games finish within a few hundred turns; 10k prevents runaway demos. */
    private static final int MAX_TURNS = 10_000;

    public void play() {
        System.out.println("Game started with " + players.size() + " players!");
        for (int turn = 0; turn < MAX_TURNS; turn++) {
            Player current = players.poll();
            int roll = dice.roll();
            int newPos = current.getPosition() + roll;

            System.out.println(current.getName() + " rolled " + roll + " (" + current.getPosition() + " -> " + newPos + ")");

            if (newPos > board.getSize()) {
                System.out.println("  Exceeds board, stays at " + current.getPosition());
                players.add(current);
                continue;
            }

            if (newPos == board.getSize()) {
                current.setPosition(newPos);
                System.out.println(current.getName() + " WINS!");
                return;
            }

            newPos = board.getFinalPosition(newPos);
            current.setPosition(newPos);
            System.out.println("  " + current.getName() + " is now at " + newPos);
            players.add(current);
        }
        System.out.println("Game aborted after " + MAX_TURNS + " turns (no winner)");
    }
}
