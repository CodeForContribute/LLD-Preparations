package lld.designpatterns.mediator;

/*
 * MEDIATOR PATTERN
 * ================
 * Intent: Define an object that ENCAPSULATES how a set of objects interact.
 *         Promotes loose coupling by keeping objects from referring to each
 *         other explicitly, and lets you vary their interaction independently.
 *
 * Think of it like an Air Traffic Controller:
 *   - Planes don't talk to each other directly (chaos!)
 *   - They all communicate THROUGH the tower (mediator)
 *   - The tower coordinates who lands, takes off, waits
 *
 * Without mediator: N objects each know about N-1 others = N*(N-1) connections
 * With mediator:    N objects each know about 1 mediator = N connections
 *
 * Real-world examples:
 *   - Chat rooms (users communicate through the room, not directly)
 *   - java.util.Timer (mediates scheduled tasks)
 *   - Spring's DispatcherServlet (mediates between controllers, views, etc.)
 *   - Dialog boxes (button clicks mediated by the dialog)
 *   - Message brokers (Kafka, RabbitMQ)
 */
public interface ChatMediator {
    void sendMessage(String message, User sender);
    void addUser(User user);
}
