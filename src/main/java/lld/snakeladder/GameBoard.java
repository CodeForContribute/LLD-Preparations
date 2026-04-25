package lld.snakeladder;

import java.util.HashMap;
import java.util.Map;

public class GameBoard {
    private final int size;
    private final Map<Integer, BoardEntity> entities;

    public GameBoard(int size) {
        this.size = size;
        this.entities = new HashMap<>();
    }

    public void addSnake(int head, int tail) {
        entities.put(head, new BoardEntity(head, tail));
    }

    public void addLadder(int bottom, int top) {
        entities.put(bottom, new BoardEntity(bottom, top));
    }

    public int getFinalPosition(int position) {
        BoardEntity entity = entities.get(position);
        if (entity != null) {
            String type = entity.isSnake() ? "Snake" : "Ladder";
            System.out.println("  " + type + "! " + entity.getStart() + " -> " + entity.getEnd());
            return entity.getEnd();
        }
        return position;
    }

    public int getSize() { return size; }
}
