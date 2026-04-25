package lld.designpatterns.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * Classic Builder: immutable object with many optional fields.
 * The object is constructed step-by-step, then frozen via build().
 */
public class Pizza {
    // All fields are final (immutable after construction)
    private final String size;
    private final String crust;
    private final String sauce;
    private final List<String> toppings;
    private final boolean extraCheese;
    private final String specialInstructions;

    // Private constructor - only Builder can create Pizza
    private Pizza(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.sauce = builder.sauce;
        this.toppings = List.copyOf(builder.toppings); // Immutable copy
        this.extraCheese = builder.extraCheese;
        this.specialInstructions = builder.specialInstructions;
    }

    @Override
    public String toString() {
        return size + " pizza: " + crust + " crust, " + sauce + " sauce, "
                + "toppings=" + toppings
                + (extraCheese ? ", EXTRA CHEESE" : "")
                + (specialInstructions != null ? " (" + specialInstructions + ")" : "");
    }

    // ── The Builder ──
    public static class Builder {
        // Required fields
        private final String size;

        // Optional fields with defaults
        private String crust = "Regular";
        private String sauce = "Tomato";
        private final List<String> toppings = new ArrayList<>();
        private boolean extraCheese = false;
        private String specialInstructions;

        public Builder(String size) {
            this.size = size; // Required parameter in constructor
        }

        public Builder crust(String crust) {
            this.crust = crust;
            return this;
        }

        public Builder sauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public Builder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }

        public Builder extraCheese() {
            this.extraCheese = true;
            return this;
        }

        public Builder specialInstructions(String s) {
            this.specialInstructions = s;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
