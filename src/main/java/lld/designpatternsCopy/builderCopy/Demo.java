package lld.designpatternsCopy.builderCopy;

public class Demo {
    public static void main(String[] args) {
        // --- Query Builder (fluent interface) ----
        System.out.println(" ==== Query Builder =====");
        String query1 = new QueryBuilder("users")
                .select("name", "email", "age")
                .where("age > 18")
                .where("active=true")
                .orderBy("name")
                .limit(10)
                .build();

        System.out.println(query1);

        String query2 = new lld.designpatterns.builder.QueryBuilder("orders")
                .where("status = 'SHIPPED'")
                .orderByDesc("created_at")
                .limit(50)
                .offset(100)
                .build();
        System.out.println(query2);

        // -- Pizza Builder (immutable object) ---
        Pizza loaded = new Pizza.PizzaBuilder("Large")
                .crust("Thin")
                .sauce("BBQ")
                .addTopping("Chicken")
                .addTopping("Onion")
                .addTopping("Peppers")
                .extraCheese()
                .build();

        System.out.println(loaded);

        // Simple pizza - only required param
        Pizza simple = new Pizza.PizzaBuilder("small").build();
        System.out.println(simple);

        /*
        * KEY BENEFITS
        * 1. Readable: pizza.Builder("Large").crust("Thin").addTopping("X").build()
        * 2. Immutable: Pizza can not be modified after build
        * 3. Optional params: no need for 10 parameter constructor
        * 4. Validation: can validate in build before creating object
        * 5. Self-documenting: .extraCheese() vs constructor(true, false, true, ...)
        * */
    }
}
