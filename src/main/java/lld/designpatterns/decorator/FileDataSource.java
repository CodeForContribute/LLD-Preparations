package lld.designpatterns.decorator;

// Base component - the real object
public class FileDataSource implements DataSource {
    private final String filename;
    private String data = "";

    public FileDataSource(String filename) { this.filename = filename; }

    @Override
    public void writeData(String data) {
        this.data = data;
        System.out.println("  [FILE] Wrote to " + filename + ": " + data);
    }

    @Override
    public String readData() {
        System.out.println("  [FILE] Read from " + filename);
        return data;
    }
}
