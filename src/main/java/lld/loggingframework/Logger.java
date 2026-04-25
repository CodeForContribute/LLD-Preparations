package lld.loggingframework;

public class Logger {
    private static Logger instance;
    private LogHandler handlerChain;
    private LogLevel minimumLevel;

    private Logger() { this.minimumLevel = LogLevel.DEBUG; }

    public static synchronized Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }

    public static void resetInstance() { instance = null; }

    public void setHandlerChain(LogHandler chain) { this.handlerChain = chain; }
    public void setMinimumLevel(LogLevel level) { this.minimumLevel = level; }

    public void log(LogLevel level, String message, String source) {
        if (level.getPriority() < minimumLevel.getPriority()) return;
        LogMessage logMsg = new LogMessage(level, message, source);
        if (handlerChain != null) handlerChain.handle(logMsg);
    }

    public void debug(String message, String source) { log(LogLevel.DEBUG, message, source); }
    public void info(String message, String source) { log(LogLevel.INFO, message, source); }
    public void warn(String message, String source) { log(LogLevel.WARN, message, source); }
    public void error(String message, String source) { log(LogLevel.ERROR, message, source); }
    public void fatal(String message, String source) { log(LogLevel.FATAL, message, source); }
}
