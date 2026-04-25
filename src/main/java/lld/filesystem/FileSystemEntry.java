package lld.filesystem;

/**
 * COMPOSITE PATTERN: FileSystemEntry is the component.
 * File is a leaf, Directory is a composite.
 */
public abstract class FileSystemEntry {
    protected final String name;
    protected Directory parent;

    protected FileSystemEntry(String name) {
        this.name = name;
    }

    public abstract long getSize();
    public abstract void display(String indent);
    public abstract int countFiles();

    public String getName() { return name; }
    public Directory getParent() { return parent; }
    public void setParent(Directory parent) { this.parent = parent; }

    public String getPath() {
        if (parent == null) return "/" + name;
        return parent.getPath() + "/" + name;
    }
}
