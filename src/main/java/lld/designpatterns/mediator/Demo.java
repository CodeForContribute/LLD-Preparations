package lld.designpatterns.mediator;

public class Demo {
    public static void main(String[] args) {
        ChatRoom room = new ChatRoom("#general");

        System.out.println("═══ Users Joining ═══");
        User alice = new RegularUser("Alice", room);
        User bob = new RegularUser("Bob", room);
        User charlie = new PremiumUser("Charlie", room);

        room.addUser(alice);
        room.addUser(bob);
        room.addUser(charlie);

        System.out.println("\n═══ Chat Messages ═══");
        alice.send("Hey everyone!");
        System.out.println();
        bob.send("Hi Alice!");
        System.out.println();
        charlie.send("What's the meeting agenda?");

        System.out.println("\n═══ New User Joins ═══");
        User dave = new RegularUser("Dave", room);
        room.addUser(dave);
        dave.send("Sorry I'm late!");

        /*
         * KEY INSIGHTS:
         * 1. Users don't know about each other - only the mediator
         * 2. All communication logic is centralized in ChatRoom
         * 3. Adding new user types = zero changes to existing users
         * 4. Mediator can add complex routing rules without affecting users
         *
         * Without mediator: each user needs references to ALL other users
         *   4 users = 12 direct connections (N * (N-1))
         * With mediator: each user needs 1 reference (to the mediator)
         *   4 users = 4 connections
         *
         * vs Observer:
         *   Observer = one-to-many broadcast, subscribers are passive
         *   Mediator = many-to-many orchestration, mediator has routing logic
         *
         * Used in: Chat systems, ATC, UI dialogs, message brokers, microservices
         */
    }
}
