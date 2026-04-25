package lld.designpatternsCopy.singletonCopy;

/*
 * Approach 1 : Eager initialization
 *
 * Pros : Thread-safe( jvm handles it), simplest
 * Cons: Instance created even if never used ( wastes mem if heavy )
 * Use When: Instance is lightweight and will definitely be used.
 *
 * */
public class EagerSingleton {
    // Instance created at class loading time.
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        System.out.println("  EagerSingleton created!");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

}
