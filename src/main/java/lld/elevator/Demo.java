package lld.elevator;

/**
 * ELEVATOR SYSTEM - Asked by: Google, Microsoft, Uber
 *
 * APPROACH:
 * 1. Model: Elevator (current floor, direction, up/down stop queues), Request, Controller
 * 2. Use SCAN algorithm (elevator algorithm): serve all requests in one direction before reversing
 * 3. Strategy pattern for elevator selection (nearest, least busy, etc.)
 * 4. TreeSet for ordered stop management - O(log n) insert, O(1) next stop
 * 5. Controller dispatches requests to best elevator via strategy
 *
 * KEY DESIGN DECISIONS:
 * - Two TreeSets (upStops, downStops) implement SCAN efficiently
 * - step() method simulates one movement - good for event-driven systems
 * - Strategy pattern lets you swap NearestElevator, LeastBusy, ZoneBased strategies
 *
 * DESIGN PATTERNS: Strategy, Observer (can add for floor notifications), State
 */
public class Demo {
    public static void main(String[] args) {
        ElevatorController controller = new ElevatorController(3, new NearestElevatorStrategy());

        controller.handleRequest(new Request(5, Direction.UP));
        controller.handleRequest(new Request(3, Direction.UP));
        controller.handleRequest(new Request(8, Direction.UP));
        controller.handleRequest(new Request(1, Direction.DOWN));

        System.out.println("\n--- Simulating elevator movement ---");
        for (int i = 0; i < 5; i++) {
            controller.stepAll();
        }

        System.out.println("\n--- Capacity demo ---");
        Elevator e1 = controller.getElevators().get(0);
        System.out.println("E1 capacity=" + e1.getCapacity() + " load=" + e1.getLoad());
        boolean boarded = e1.board(e1.getCapacity());
        System.out.println("Board-all succeeded=" + boarded + " isFull=" + e1.isFull());
        System.out.println("Board-one-more succeeded=" + e1.board(1));
    }
}
