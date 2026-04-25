package lld.designpatterns.mediator;

// Colleague - communicates through the mediator, NOT directly with other users
public abstract class User {
    protected final String name;
    protected final ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() { return name; }

    // Send goes THROUGH the mediator
    public abstract void send(String message);

    // Receive is called BY the mediator
    public abstract void receive(String message, String fromUser);
}
