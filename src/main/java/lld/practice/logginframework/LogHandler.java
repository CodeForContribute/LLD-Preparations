package lld.practice.logginframework;

public abstract class LogHandler {
    protected LogLevel level;
    protected LogHandler nextHandler;

    public LogHandler(LogLevel level) {
        this.level = level;
    }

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
