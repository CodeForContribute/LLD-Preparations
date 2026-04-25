package lld.filesystem;

import java.util.List;

/**
 * FILE SYSTEM - Asked by: Google, Microsoft, Amazon
 *
 * APPROACH:
 * 1. COMPOSITE PATTERN: FileSystemEntry (abstract), File (leaf), Directory (composite)
 * 2. Directory contains list of FileSystemEntry - can hold files and other directories
 * 3. Operations (getSize, display, countFiles) work recursively through the tree
 * 4. Search: find by name (DFS), find by extension (recursive collect)
 *
 * KEY DESIGN DECISIONS:
 * - Composite pattern: treat files and directories uniformly
 * - Directory.getSize() recursively sums all child sizes
 * - Parent reference for building full paths (getPath traverses up)
 * - display() uses indentation for visual tree structure
 * - findByExtension() demonstrates recursive search on composite
 *
 * DEMONSTRATES: Composite Pattern (the key structural pattern!)
 *
 * DESIGN PATTERNS: Composite, Iterator (traversal), Visitor (can add for operations)
 */
public class Demo {
    public static void main(String[] args) {
        Directory root = new Directory("root");
        Directory src = new Directory("src");
        Directory docs = new Directory("docs");
        Directory main = new Directory("main");

        root.add(src);
        root.add(docs);
        root.add(new File("README.md", 1024));

        src.add(main);
        src.add(new File("pom.xml", 2048));

        main.add(new File("App.java", 4096));
        main.add(new File("Utils.java", 2048));
        main.add(new File("Config.java", 1024));

        docs.add(new File("design.md", 8192));
        docs.add(new File("api.md", 4096));
        docs.add(new File("diagram.png", 65536));

        System.out.println("=== File System Tree ===");
        root.display("");

        System.out.println("\nTotal size: " + root.getSize() + " bytes");
        System.out.println("Total files: " + root.countFiles());

        System.out.println("\n--- Search .java files ---");
        List<File> javaFiles = root.findByExtension("java");
        javaFiles.forEach(f -> System.out.println("  " + f.getPath() + " (" + f.getSize() + " bytes)"));

        System.out.println("\n--- Search .md files ---");
        List<File> mdFiles = root.findByExtension("md");
        mdFiles.forEach(f -> System.out.println("  " + f.getPath()));

        System.out.println("\n--- Find by name ---");
        FileSystemEntry found = root.find("Utils.java");
        if (found != null) System.out.println("Found: " + found.getPath());
    }
}
