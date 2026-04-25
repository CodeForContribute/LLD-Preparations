package lld.elevator;

import java.util.List;

public class NearestElevatorStrategy implements ElevatorSelectionStrategy {
    @Override
    public Elevator selectElevator(List<Elevator> elevators, Request request) {
        Elevator best = null;
        int minDistance = Integer.MAX_VALUE;
        for (Elevator e : elevators) {
            if (e.isFull()) continue;            // skip at-capacity cars
            int dist = Math.abs(e.getCurrentFloor() - request.getFloor());
            if (e.isIdle() && dist < minDistance) {
                best = e;
                minDistance = dist;
            } else if (e.getDirection() == request.getDirection() && dist < minDistance) {
                best = e;
                minDistance = dist;
            }
        }
        if (best == null) {
            best = elevators.stream()
                    .filter(e -> !e.isFull())
                    .min((a, b) -> Integer.compare(a.getPendingStops(), b.getPendingStops()))
                    .orElse(elevators.get(0));
        }
        return best;
    }
}
