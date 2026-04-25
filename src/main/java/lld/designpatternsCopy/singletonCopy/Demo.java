package lld.designpatternsCopy.singletonCopy;


import lld.designpatterns.singleton.ConfigManager;

public class Demo {
    public static void main(String[] args) {
        // --1 . Eager Singleton
        System.out.println("═══ Eager Singleton ═══");
        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();
        System.out.println("Same instance ? " + (e1 == e2)); // true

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
