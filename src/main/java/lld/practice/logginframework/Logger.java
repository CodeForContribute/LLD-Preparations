package lld.practice.logginframework;

public class Logger {
    private static volatile Logger instance;
    private LogHandler handlerChain;
    private LogLevel minLevel;

    private Logger() {
        this.minLevel = LogLevel.DEBUG;
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public static void resetInstance() {
        instance = null;
    }

    public void setHandlerChain(LogHandler chain) {
        this.handlerChain = chain;
    }

    public void setMinLevel(LogLevel level) {
        this.minLevel = level;
    }

    public void log(LogLevel level, String message, String source) {
        if (level.getPriority() < minLevel.getPriority()) return;
        LogMessage logMessage = new LogMessage(level, message, source);
        if (handlerChain != null) handlerChain.handle(logMessage);
    }
    public void debug(String message, String source) { log(LogLevel.DEBUG, message, source); }
    public void info(String message, String source) { log(LogLevel.INFO, message, source); }
    public void warn(String message, String source) { log(LogLevel.WARN, message, source); }
    public void error(String message, String source) { log(LogLevel.ERROR, message, source); }
    public void fatal(String message, String source) { log(LogLevel.FATAL, message, source); }
}
