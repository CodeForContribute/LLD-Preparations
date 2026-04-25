package lld.loggingframework;

public class FileHandler extends LogHandler {
    private final String filename;

    public FileHandler(LogLevel level, String filename) {
        super(level);
        this.filename = filename;
    }

    @Override
    protected void write(LogMessage message) {
        // In real implementation, write to file
        System.out.println("FILE(" + filename + "): " + message);
    }
}
