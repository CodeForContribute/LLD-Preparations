package lld.designpatternsCopy.mediatorCopy;


public class RegularUser extends User {

    public RegularUser(String name, ChatMediator chatMediator) {
        super(name, chatMediator);
    }

    @Override
    public void send(String message) {
        System.out.println("  " + name + " sends: " + message);
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message, String fromUser) {
        System.out.println("    [" + name + " received] " + fromUser + ": " + message);

    }
}
