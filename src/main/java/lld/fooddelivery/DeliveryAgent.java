package lld.fooddelivery;

public class DeliveryAgent {
    private final String id;
    private final String name;
    private volatile boolean available;
    private volatile Location location;

    public DeliveryAgent(String id, String name) {
        this(id, name, null);
    }

    public DeliveryAgent(String id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.available = true;
    }

    public void assign() { available = false; }
    public void free() { available = true; }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return available; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
