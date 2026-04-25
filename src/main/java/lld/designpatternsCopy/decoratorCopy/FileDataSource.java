package lld.designpatternsCopy.decoratorCopy;

// Base component - the real object
public class FileDataSource implements DataSource {

    private final String filename;
    private String data = "";

    public FileDataSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        this.data = data;
    }

    @Override
    public String readData() {
        System.out.println("  [FILE] Read from " + filename);
        return data;
    }
}
