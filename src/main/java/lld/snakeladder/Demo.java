package lld.snakeladder;

/**
 * SNAKE AND LADDER - Asked by: Amazon, Microsoft, Walmart
 *
 * APPROACH:
 * 1. GameBoard has a map of position -> BoardEntity (snake or ladder)
 * 2. Players take turns rolling dice, moving forward
 * 3. If landing on snake head -> slide down; ladder bottom -> climb up
 * 4. First player to reach exactly board size wins
 * 5. Queue-based turn management for any number of players
 *
 * KEY DESIGN DECISIONS:
 * - BoardEntity unifies snakes and ladders (start > end = snake)
 * - Queue<Player> naturally handles round-robin turns
 * - Board.getFinalPosition() chains entity effects
 * - Dice is injectable (can mock for testing)
 *
 * DESIGN PATTERNS: Factory (board entities), Template Method
 */
public class Demo {
    public static void main(String[] args) {
        GameBoard board = new GameBoard(100);
        // Snakes
        board.addSnake(99, 10);
        board.addSnake(65, 25);
        board.addSnake(48, 8);
        board.addSnake(35, 6);
        // Ladders
        board.addLadder(2, 38);
        board.addLadder(7, 14);
        board.addLadder(21, 42);
        board.addLadder(51, 67);
        board.addLadder(71, 91);

        Dice dice = new Dice(6);
        SnakeLadderGame game = new SnakeLadderGame(board, dice);
        game.addPlayer(new Player("Alice"));
        game.addPlayer(new Player("Bob"));
        game.play();
    }
}
