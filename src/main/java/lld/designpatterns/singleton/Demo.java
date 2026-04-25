package lld.designpatterns.singleton;

/**
 * ═══════════════════════════════════════════════════════════════
 *                    SINGLETON PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Ensures a class has only ONE instance and provides a global
 *   point of access to it.
 *
 * WHEN TO USE IN LLD:
 *   - Database connection pool (one pool shared by all)
 *   - Logger (one logger for the application)
 *   - Configuration manager (one config)
 *   - Cache (one global cache)
 *   - Thread pool
 *
 * THREE COMMON IMPLEMENTATIONS SHOWN BELOW:
 *   1. Eager (simplest, thread-safe)
 *   2. Lazy with synchronized (thread-safe, lazy)
 *   3. Double-checked locking (best for interviews)
 *
 * INTERVIEW TIP:
 *   Know all 3, but use #3 (double-checked locking) in interviews.
 *   Also mention: "In real projects, I'd use an enum singleton
 *   or dependency injection framework."
 */
public class Demo {
    public static void main(String[] args) {
        // ── 1. Eager Singleton ──
        System.out.println("═══ Eager Singleton ═══");
        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();
        System.out.println("Same instance? " + (e1 == e2)); // true

        // ── 2. Thread-Safe Lazy Singleton ──
        System.out.println("\n═══ Thread-Safe Singleton ═══");
        ThreadSafeSingleton t1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton t2 = ThreadSafeSingleton.getInstance();
        System.out.println("Same instance? " + (t1 == t2)); // true

        // ── 3. Double-Checked Locking ──
        System.out.println("\n═══ Double-Checked Locking Singleton ═══");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("Same instance? " + (db1 == db2)); // true
        db1.query("SELECT * FROM users");

        // ── 4. Enum Singleton (Joshua Bloch recommended) ──
        System.out.println("\n═══ Enum Singleton ═══");
        ConfigManager.INSTANCE.setProperty("app.name", "LLD Solutions");
        System.out.println("App: " + ConfigManager.INSTANCE.getProperty("app.name"));
    }
}
