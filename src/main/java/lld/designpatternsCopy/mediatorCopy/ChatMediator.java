package lld.designpatternsCopy.mediatorCopy;

/*
* Mediator Pattern
* Intent : Define an object that encapsulates how a set of object interact.
*           Promotes loose coupling by keeping objects from referring to each other explicitly,
*           and lets u vary their interaction independently.
*
* Think of it like an Air Traffic Controller:
*   - Planes don't like talk to each other directly.
*   - They all communicate through the tower( mediator).
*   - The tower coordinates who lands, takes off, waits
*
* Without mediator: N Objects each know about N-1 other objects
* With mediator: N Objects each know about 1 mediator = N connections.
*
* Real World examples:
*   - Chat rooms - users communicate through the room, not directly.
*   - java.util.Timer - mediates scheduled tasks.
*   - Spring's DispatcherServlet - mediates between Controller and views
*   - Message brokers - Kafka, RabbitMQ
*
*
* */
public interface ChatMediator {
    void sendMessage(String message, User sender);
    void addUser(User user);
}
