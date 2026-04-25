package lld.designpatterns.mediator;

// Different type of colleague - same mediator interface
public class PremiumUser extends User {

    public PremiumUser(String name, ChatMediator mediator) {
        super(name, mediator);
    }

    @Override
    public void send(String message) {
        System.out.println("  " + name + " [PREMIUM] sends: " + message);
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message, String fromUser) {
        System.out.println("    [" + name + " received] " + fromUser + ": " + message);
    }
}
