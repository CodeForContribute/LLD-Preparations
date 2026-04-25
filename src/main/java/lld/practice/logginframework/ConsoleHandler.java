package lld.practice.logginframework;

public class ConsoleHandler extends LogHandler {

    public ConsoleHandler(LogLevel logLevel) {
        super(logLevel);
    }

    @Override
    protected void write(LogMessage message) {
        System.out.println("CONSOLE: " + message);
    }
}
