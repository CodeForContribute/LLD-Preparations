package lld.designpatternsCopy.mediatorCopy;

public class Demo {
    public static void main(String[] args) {
        ChatRoom chatRoom = new ChatRoom("#general");
        System.out.println("==== Users joining ====");
        User alice = new RegularUser("Alice", chatRoom);
        User bob = new RegularUser("Bob", chatRoom);
        User charlie = new RegularUser("Charlie", chatRoom);
        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);

        System.out.println("\n═══ Chat Messages ═══");
        alice.send("Hey everyone");
        System.out.println();
        bob.send("Hi Alice");
        System.out.println();
        charlie.send("What's the meeting agenda?");

        System.out.println("\n═══ New User Joins ═══");
        User dave = new RegularUser("Dave", chatRoom);
        chatRoom.addUser(dave);
        dave.send("Sorry I'm late!");

        /*
        KEY INSIGHTS
           1. Users don't know about each other - only the mediator
           2. All communication logic is centralized in ChatRoom.
           3. Adding a new user types = zero changes to existing users.
        *
        *
        *
        *
        *
        * */
    }
}
