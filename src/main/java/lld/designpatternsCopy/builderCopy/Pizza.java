package lld.designpatternsCopy.builderCopy;

import java.util.ArrayList;
import java.util.List;

/**
 * Classic Builder: immutable object with many optional fields.
 * The object is constructed step-by-step, then frozen via build().
 */
public class Pizza {
    // All fields are final ( Immutable after construction)
    private final String size;
    private final String crust;
    private final String sauce;
    private final List<String> toppings;
    private final boolean extraCheese;
    private final String specialInstructions;

    // private constructor - Only Builder can create pizza
    private Pizza(PizzaBuilder pizzaBuilder) {
        this.size = pizzaBuilder.size;
        this.crust = pizzaBuilder.crust;
        this.sauce = pizzaBuilder.sauce;
        this.toppings = pizzaBuilder.toppings;
        this.extraCheese = pizzaBuilder.extraCheese;
        this.specialInstructions = pizzaBuilder.specialInstructions;
    }

    @Override
    public String toString() {
        return size + " pizza: " + crust + " crust, " + sauce + " sauce, "
                + "toppings=" + toppings
                + (extraCheese ? ", EXTRA CHEESE" : "")
                + (specialInstructions != null ? " (" + specialInstructions + ")" : "");
    }

    // -- The Builder --
    public static class PizzaBuilder {
        // required fields
        private final String size;
        // Optional fields with defaults
        private String crust = "Regular";
        private String sauce = "Tomato";
        private final List<String> toppings = new ArrayList<>();
        private boolean extraCheese = false;
        private String specialInstructions;

        public PizzaBuilder(String size) {
            this.size = size;
        }  // required params

        public PizzaBuilder crust(String crust) {
            this.crust = crust;
            return this;
        }

        public PizzaBuilder sauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public PizzaBuilder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }

        public PizzaBuilder extraCheese() {
            this.extraCheese = true;
            return this;
        }

        public PizzaBuilder specialInstructions(String s) {
            this.specialInstructions = s;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }

}
