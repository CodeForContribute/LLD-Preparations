package lld.loggingframework;

/**
 * LOGGING FRAMEWORK - Asked by: Amazon, Uber, Microsoft
 *
 * APPROACH:
 * 1. Singleton Logger with configurable minimum log level
 * 2. Chain of Responsibility for handlers: Console -> File -> Alert
 * 3. Each handler has its own threshold (e.g., Console: DEBUG, File: WARN, Alert: ERROR)
 * 4. LogMessage is immutable with timestamp, level, source, message
 *
 * KEY DESIGN DECISIONS:
 * - Chain of Responsibility: each handler independently decides whether to log
 * - Handlers are composable - add/remove handlers at runtime
 * - Singleton ensures single logger instance
 * - LogLevel enum with priority for comparison
 * - Thread-safe singleton with synchronized
 *
 * DESIGN PATTERNS: Singleton, Chain of Responsibility, Observer
 */
public class Demo {
    public static void main(String[] args) {
        Logger.resetInstance();
        Logger logger = Logger.getInstance();

        // Build handler chain: console (all) -> file (WARN+) -> alert handler not shown
        ConsoleHandler console = new ConsoleHandler(LogLevel.DEBUG);
        FileHandler file = new FileHandler(LogLevel.WARN, "app.log");
        console.setNext(file);

        logger.setHandlerChain(console);

        logger.debug("Application starting", "Main");
        logger.info("User logged in", "AuthService");
        logger.warn("Disk space low", "MonitorService");
        logger.error("Database connection failed", "DBService");
        logger.fatal("System out of memory", "JVM");

        System.out.println("\n--- Set minimum level to WARN ---");
        logger.setMinimumLevel(LogLevel.WARN);
        logger.debug("This won't show", "Main");
        logger.info("This won't show either", "Main");
        logger.warn("This will show", "Main");
        logger.error("This will also show", "Main");
    }
}
