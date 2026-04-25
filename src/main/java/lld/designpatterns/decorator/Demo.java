package lld.designpatterns.decorator;

/**
 * ═══════════════════════════════════════════════════════════════
 *                    DECORATOR PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Attach additional behavior to an object dynamically.
 *   Decorators provide a flexible alternative to subclassing
 *   for extending functionality.
 *
 * KEY IDEA:
 *   Decorator wraps the original object and implements the SAME interface.
 *   This allows wrapping decorators in decorators (like Russian dolls).
 *
 * COMPOSITION ORDER MATTERS:
 *   Logging(Encryption(Compression(File)))
 *   Write: Log -> Encrypt -> Compress -> File
 *   Read:  File -> Decompress -> Decrypt -> Log
 *
 * WHEN TO USE IN LLD:
 *   - "Add X without modifying existing code" (logging, retry, cache, auth)
 *   - Java I/O streams: BufferedReader(InputStreamReader(FileInputStream))
 *   - Middleware: AuthDecorator(LogDecorator(RateLimitDecorator(Service)))
 *   - Notification: retry + logging + rate-limit around actual sender
 *
 * DECORATOR vs STRATEGY:
 *   - Strategy: swap entire algorithm
 *   - Decorator: add layers around existing behavior
 *
 * BENEFITS:
 *   ✓ Add/remove behavior at runtime
 *   ✓ Combine behaviors: Logging + Encryption + Compression
 *   ✓ Single Responsibility: each decorator does one thing
 *   ✓ Open/Closed: add new decorators without changing existing ones
 */
public class Demo {
    public static void main(String[] args) {
        // ── 1. Plain file (no decorators) ──
        System.out.println("═══ Plain File ═══");
        DataSource plainFile = new FileDataSource("data.txt");
        plainFile.writeData("Hello World");
        plainFile.readData();

        // ── 2. File + Encryption ──
        System.out.println("\n═══ Encrypted File ═══");
        DataSource encrypted = new EncryptionDecorator(new FileDataSource("secret.txt"));
        encrypted.writeData("Secret Password 123");
        System.out.println("Read back: " + encrypted.readData());

        // ── 3. File + Compression + Encryption + Logging (stacked!) ──
        System.out.println("\n═══ Full Stack: Logging + Encryption + Compression + File ═══");
        DataSource fullStack = new LoggingDecorator(
                new EncryptionDecorator(
                        new CompressionDecorator(
                                new FileDataSource("production.dat")
                        )
                )
        );
        System.out.println("--- Write ---");
        fullStack.writeData("Sensitive production data that needs all protections");
        System.out.println("\n--- Read ---");
        fullStack.readData();

        /*
         * NOTICE: FileDataSource never changed! We added logging, encryption,
         * and compression by wrapping it in decorators. Each decorator is
         * independent and reusable with ANY DataSource.
         *
         * Real-world Java uses this everywhere:
         *   new BufferedReader(new InputStreamReader(new FileInputStream("f")))
         */
    }
}
