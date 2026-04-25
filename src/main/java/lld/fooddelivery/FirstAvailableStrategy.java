package lld.fooddelivery;

import java.util.List;

public class FirstAvailableStrategy implements DeliveryAssignmentStrategy {
    @Override
    public DeliveryAgent assignAgent(List<DeliveryAgent> agents, Order order) {
        return agents.stream()
                .filter(DeliveryAgent::isAvailable)
                .findFirst()
                .orElse(null);
    }
}
