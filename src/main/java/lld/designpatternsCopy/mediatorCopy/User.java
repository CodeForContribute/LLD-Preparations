package lld.designpatternsCopy.mediatorCopy;


// Colleague - communicate through the mediator
public abstract class User {
    protected final String name;
    protected final ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName(){
        return name;
    }
    // send goes Through the mediator
    public abstract void send(String message);

    // Receive is called by the mediator
    public abstract void receive(String message, String fromUser);
}
