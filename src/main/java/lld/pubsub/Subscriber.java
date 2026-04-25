package lld.pubsub;

public interface Subscriber {
    String getId();
    void onMessage(String topic, Message message);
}
