package lld.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

// CONCRETE MEDIATOR - manages all communication between users
public class ChatRoom implements ChatMediator {
    private final String roomName;
    private final List<User> users = new ArrayList<>();

    public ChatRoom(String roomName) {
        this.roomName = roomName;
    }

    @Override
    public void addUser(User user) {
        users.add(user);
        System.out.println("  >> " + user.getName() + " joined " + roomName);
    }

    @Override
    public void sendMessage(String message, User sender) {
        // Mediator decides WHO gets the message (everyone except sender)
        // This logic is centralized here, not spread across User objects
        for (User user : users) {
            if (user != sender) {
                user.receive(message, sender.getName());
            }
        }
    }

    public String getRoomName() { return roomName; }
}
