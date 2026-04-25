package lld.filesystem;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Composite node: contains other FileSystemEntry objects (files and directories).
 */
public class Directory extends FileSystemEntry {
    private final List<FileSystemEntry> children;

    public Directory(String name) {
        super(name);
        this.children = new ArrayList<>();
    }

    public void add(FileSystemEntry entry) {
        entry.setParent(this);
        children.add(entry);
    }

    public void remove(FileSystemEntry entry) {
        children.remove(entry);
        entry.setParent(null);
    }

    public FileSystemEntry find(String name) {
        for (FileSystemEntry entry : children) {
            if (entry.getName().equals(name)) return entry;
            if (entry instanceof Directory dir) {
                FileSystemEntry found = dir.find(name);
                if (found != null) return found;
            }
        }
        return null;
    }

    public List<File> findByExtension(String ext) {
        List<File> result = new ArrayList<>();
        for (FileSystemEntry entry : children) {
            if (entry instanceof File file && file.getExtension().equals(ext)) {
                result.add(file);
            } else if (entry instanceof Directory dir) {
                result.addAll(dir.findByExtension(ext));
            }
        }
        return result;
    }

    @Override
    public long getSize() {
        return children.stream().mapToLong(FileSystemEntry::getSize).sum();
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📁 " + name + "/");
        for (FileSystemEntry entry : children) {
            entry.display(indent + "  ");
        }
    }

    @Override
    public int countFiles() {
        return children.stream().mapToInt(FileSystemEntry::countFiles).sum();
    }

    public List<FileSystemEntry> getChildren() { return children; }
}
