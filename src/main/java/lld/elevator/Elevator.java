package lld.elevator;

import java.util.TreeSet;

public class Elevator {
    public static final int DEFAULT_CAPACITY = 10;

    private final int id;
    private final int capacity;
    private int currentFloor;
    private int load;              // number of occupants
    private Direction direction;
    private final TreeSet<Integer> upStops;
    private final TreeSet<Integer> downStops;

    public Elevator(int id) { this(id, DEFAULT_CAPACITY); }

    public Elevator(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.currentFloor = 0;
        this.direction = Direction.IDLE;
        this.upStops = new TreeSet<>();
        this.downStops = new TreeSet<>();
    }

    public int getCapacity() { return capacity; }
    public int getLoad() { return load; }
    public boolean isFull() { return load >= capacity; }

    /** Returns true if passenger boarded; false if at-capacity. */
    public synchronized boolean board(int passengers) {
        if (load + passengers > capacity) return false;
        load += passengers;
        return true;
    }

    public synchronized void disembark(int passengers) {
        load = Math.max(0, load - passengers);
    }

    public void addStop(int floor) {
        if (floor > currentFloor) {
            upStops.add(floor);
        } else if (floor < currentFloor) {
            downStops.add(floor);
        }
        if (direction == Direction.IDLE) {
            direction = floor > currentFloor ? Direction.UP : Direction.DOWN;
        }
    }

    public void step() {
        if (direction == Direction.UP) {
            if (!upStops.isEmpty()) {
                currentFloor = upStops.pollFirst();
                System.out.println("Elevator " + id + " stopped at floor " + currentFloor + " (going UP)");
            }
            if (upStops.isEmpty()) {
                direction = downStops.isEmpty() ? Direction.IDLE : Direction.DOWN;
            }
        } else if (direction == Direction.DOWN) {
            if (!downStops.isEmpty()) {
                currentFloor = downStops.pollLast();
                System.out.println("Elevator " + id + " stopped at floor " + currentFloor + " (going DOWN)");
            }
            if (downStops.isEmpty()) {
                direction = upStops.isEmpty() ? Direction.IDLE : Direction.UP;
            }
        }
    }

    public boolean isIdle() { return direction == Direction.IDLE; }
    public int getCurrentFloor() { return currentFloor; }
    public Direction getDirection() { return direction; }
    public int getId() { return id; }
    public int getPendingStops() { return upStops.size() + downStops.size(); }
}
