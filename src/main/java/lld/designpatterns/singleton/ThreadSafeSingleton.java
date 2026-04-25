package lld.designpatterns.singleton;

/*
 * APPROACH 2: LAZY + SYNCHRONIZED
 *
 * Pros: Lazy (created on first use), thread-safe
 * Cons: synchronized on EVERY call (slow if called frequently)
 * Use when: Simplicity preferred over performance
 */
public class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
        System.out.println("  ThreadSafeSingleton created!");
    }

    // Entire method is synchronized - safe but slow
    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
}
