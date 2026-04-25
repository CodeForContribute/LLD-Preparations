package lld.designpatterns.singleton;

/*
 * APPROACH 1: EAGER INITIALIZATION
 *
 * Pros: Thread-safe (JVM handles it), simplest
 * Cons: Instance created even if never used (wastes memory if heavy)
 * Use when: Instance is lightweight and will definitely be used
 */
public class EagerSingleton {
    // Instance created at class loading time
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        System.out.println("  EagerSingleton created!");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}
