package lld.pubsub;

public class PrintSubscriber implements Subscriber {
    private final String id;

    public PrintSubscriber(String id) { this.id = id; }

    @Override
    public String getId() { return id; }

    @Override
    public void onMessage(String topic, Message message) {
        System.out.println("[" + id + "] Received on '" + topic + "': " + message.getContent());
    }
}
