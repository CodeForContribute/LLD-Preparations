package lld.pubsub;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MessageBroker {
    private static MessageBroker instance;
    private final Map<String, Topic> topics = new ConcurrentHashMap<>();

    private MessageBroker() {}

    public static synchronized MessageBroker getInstance() {
        if (instance == null) instance = new MessageBroker();
        return instance;
    }

    public static void resetInstance() { instance = null; }

    public Topic createTopic(String name) {
        return topics.computeIfAbsent(name, Topic::new);
    }

    public void subscribe(String topicName, Subscriber subscriber) {
        Topic topic = topics.get(topicName);
        if (topic == null) throw new IllegalArgumentException("Topic not found: " + topicName);
        topic.subscribe(subscriber);
    }

    public void publish(String topicName, Message message) {
        Topic topic = topics.get(topicName);
        if (topic == null) throw new IllegalArgumentException("Topic not found: " + topicName);
        topic.publish(message);
    }

    public void unsubscribe(String topicName, Subscriber subscriber) {
        Topic topic = topics.get(topicName);
        if (topic != null) topic.unsubscribe(subscriber);
    }
}
