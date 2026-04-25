package lld.designpatternsCopy.singletonCopy;

/*
 * Approach 2 : LAZY + Synchronized
 * pros : Lazy - ( created on first use ), thread-safe
 * Cons: synchronized on every call ( slow if called freq)
 * Use when: Simplicity preferred over performance
 * */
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
