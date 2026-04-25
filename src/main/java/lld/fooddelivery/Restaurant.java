package lld.fooddelivery;

import java.util.*;

public class Restaurant {
    private final String id;
    private final String name;
    private final Map<String, MenuItem> menu;
    private final Location location;
    private boolean open;

    public Restaurant(String id, String name) {
        this(id, name, null);
    }

    public Restaurant(String id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.menu = new LinkedHashMap<>();
        this.location = location;
        this.open = true;
    }

    public Location getLocation() { return location; }

    public void addMenuItem(MenuItem item) { menu.put(item.getId(), item); }
    public MenuItem getMenuItem(String itemId) { return menu.get(itemId); }
    public Collection<MenuItem> getMenu() { return menu.values(); }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
}
