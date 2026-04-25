package lld.practice.logginframework;

public class FileHandler extends LogHandler {

    private final String filename;

    public FileHandler(LogLevel level, String filename) {
        super(level);
        this.filename = filename;
    }

    @Override
    protected void write(LogMessage message) {
        // in real implementation, write to a file
        System.out.println("FILE(" + filename + "): " + message);
    }
}
