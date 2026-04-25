package lld.onlineshopping;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private int stock;

    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public synchronized boolean reduceStock(int qty) {
        if (stock >= qty) { stock -= qty; return true; }
        return false;
    }

    public void restoreStock(int qty) { stock += qty; }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
}
