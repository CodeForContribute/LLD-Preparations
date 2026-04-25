package lld.loggingframework;

/**
 * Chain of Responsibility: each handler checks if it should handle
 * the log level, then passes to next handler.
 */
public abstract class LogHandler {
    protected LogLevel level;
    protected LogHandler nextHandler;

    public LogHandler(LogLevel level) { this.level = level; }

    public LogHandler setNext(LogHandler next) {
        this.nextHandler = next;
        return next;
    }

    public void handle(LogMessage message) {
        if (message.getLevel().getPriority() >= level.getPriority()) {
            write(message);
        }
        if (nextHandler != null) {
            nextHandler.handle(message);
        }
    }

    protected abstract void write(LogMessage message);
}
