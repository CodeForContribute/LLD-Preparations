package lld.vendingmachine;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, Product> products;
    private final Map<String, Integer> quantities;

    public Inventory() {
        this.products = new HashMap<>();
        this.quantities = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        products.put(product.getName(), product);
        quantities.merge(product.getName(), quantity, Integer::sum);
    }

    public Product getProduct(String name) { return products.get(name); }
    public boolean isAvailable(String name) { return quantities.getOrDefault(name, 0) > 0; }

    public void reduceQuantity(String name) {
        quantities.computeIfPresent(name, (k, v) -> v - 1);
    }

    public void display() {
        products.forEach((name, product) ->
            System.out.println("  " + name + " - $" + product.getPrice() + " (qty: " + quantities.get(name) + ")"));
    }
}
