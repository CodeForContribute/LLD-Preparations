package lld.designpatterns.singleton;

/*
 * APPROACH 3: DOUBLE-CHECKED LOCKING (Best for interviews!)
 *
 * Pros: Lazy, thread-safe, fast (synchronized only on first creation)
 * Cons: Slightly more complex
 * Use when: You want lazy + thread-safe + performance
 *
 * WHY volatile?
 *   Without it, Thread A might see a partially constructed object.
 *   volatile ensures the instance is fully initialized before visible.
 */
public class DatabaseConnection {
    // volatile prevents instruction reordering
    private static volatile DatabaseConnection instance;
    private final String connectionUrl;

    private DatabaseConnection() {
        this.connectionUrl = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("  DatabaseConnection created: " + connectionUrl);
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {                    // First check (no lock)
            synchronized (DatabaseConnection.class) {
                if (instance == null) {            // Second check (with lock)
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("  Executing: " + sql + " on " + connectionUrl);
    }
}
