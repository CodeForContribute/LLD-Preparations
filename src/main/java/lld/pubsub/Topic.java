package lld.pubsub;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Topic {
    private final String name;
    private final List<Subscriber> subscribers;
    private final List<Message> messageHistory;

    public Topic(String name) {
        this.name = name;
        this.subscribers = new CopyOnWriteArrayList<>();
        this.messageHistory = new ArrayList<>();
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println(subscriber.getId() + " subscribed to '" + name + "'");
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println(subscriber.getId() + " unsubscribed from '" + name + "'");
    }

    public void publish(Message message) {
        messageHistory.add(message);
        for (Subscriber sub : subscribers) {
            sub.onMessage(name, message);
        }
    }

    public String getName() { return name; }
    public List<Subscriber> getSubscribers() { return subscribers; }
}
