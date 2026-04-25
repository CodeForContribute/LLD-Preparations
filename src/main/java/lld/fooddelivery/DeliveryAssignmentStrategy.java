package lld.fooddelivery;

import java.util.List;

public interface DeliveryAssignmentStrategy {
    /**
     * Pick an agent for the given order. `order` is passed so location-aware
     * strategies can use the pickup point; first-available can ignore it.
     */
    DeliveryAgent assignAgent(List<DeliveryAgent> agents, Order order);

    /** Legacy signature retained so older call sites still compile. */
    default DeliveryAgent assignAgent(List<DeliveryAgent> agents) {
        return assignAgent(agents, null);
    }
}
