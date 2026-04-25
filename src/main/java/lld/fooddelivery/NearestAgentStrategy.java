package lld.fooddelivery;

import java.util.List;

/**
 * Nearest-agent-to-restaurant strategy. Ties broken by first occurrence.
 * Falls back to any available agent if nobody has a location set.
 */
public class NearestAgentStrategy implements DeliveryAssignmentStrategy {

    @Override
    public DeliveryAgent assignAgent(List<DeliveryAgent> agents, Order order) {
        if (order == null || order.getRestaurant().getLocation() == null) {
            return agents.stream().filter(DeliveryAgent::isAvailable).findFirst().orElse(null);
        }
        Location pickup = order.getRestaurant().getLocation();
        return agents.stream()
                .filter(DeliveryAgent::isAvailable)
                .filter(a -> a.getLocation() != null)
                .min((a, b) -> Double.compare(
                        pickup.distanceKm(a.getLocation()),
                        pickup.distanceKm(b.getLocation())))
                .orElseGet(() -> agents.stream()
                        .filter(DeliveryAgent::isAvailable)
                        .findFirst().orElse(null));
    }
}
