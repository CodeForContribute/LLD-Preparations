package lld.elevator;

import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private final List<Elevator> elevators;
    private final ElevatorSelectionStrategy strategy;

    public ElevatorController(int numElevators, ElevatorSelectionStrategy strategy) {
        this.elevators = new ArrayList<>();
        for (int i = 1; i <= numElevators; i++) {
            elevators.add(new Elevator(i));
        }
        this.strategy = strategy;
    }

    public void handleRequest(Request request) {
        Elevator elevator = strategy.selectElevator(elevators, request);
        elevator.addStop(request.getFloor());
        System.out.println("Request for floor " + request.getFloor() + " assigned to Elevator " + elevator.getId());
    }

    public void stepAll() {
        for (Elevator e : elevators) {
            e.step();
        }
    }

    public List<Elevator> getElevators() { return elevators; }
}
