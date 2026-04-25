package lld.filesystem;

/**
 * Leaf node in Composite pattern.
 */
public class File extends FileSystemEntry {
    private final long size;
    private final String extension;

    public File(String name, long size) {
        super(name);
        this.size = size;
        int dotIndex = name.lastIndexOf('.');
        this.extension = dotIndex >= 0 ? name.substring(dotIndex + 1) : "";
    }

    @Override
    public long getSize() { return size; }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📄 " + name + " (" + size + " bytes)");
    }

    @Override
    public int countFiles() { return 1; }

    public String getExtension() { return extension; }
}
