package lld.designpatternsCopy.compositeCopy;

public class Demo {
    public static void main(String[] args) {
        // Build a file system tree
        Directory root = new Directory("project");

        Directory src = new Directory("src");
        src.add(new File("Main.java", 15));
        src.add(new File("Utils.java", 8));

        Directory test = new Directory("test");
        test.add(new File("MainTest.java", 12));

        Directory resources = new Directory("resources");
        resources.add(new File("config.yml", 3));
        resources.add(new File("data.json", 45));

        root.add(src);
        root.add(test);
        root.add(resources);
        root.add(new File("README.md", 5));
        root.add(new File("pom.xml", 2));

        System.out.println("═══ File System Tree ═══");
        root.display("");

        System.out.println("\n═══ Uniform Treatment ═══");
        // Client code treats File and Directory EXACTLY the same!
        FileSystemComponent file = new File("notes.txt", 10);
        FileSystemComponent dir = src;

        System.out.println("  " + file.getName() + " size: " + file.getSize() + " KB");
        System.out.println("  " + dir.getName() + " size: " + dir.getSize() + " KB");

        /*
         * KEY INSIGHTS:
         * 1. Client treats Leaf (File) and Composite (Directory) uniformly
         * 2. Tree operations (getSize, display) work recursively through composition
         * 3. Adding new component types is easy - just implement the interface
         * 4. This IS the pattern behind:
         *    - java.awt.Component / Container
         *    - HTML DOM (element.children)
         *    - React component trees
         *    - File system APIs
         * 5. Trade-off: harder to restrict what goes into a composite
         *    (e.g., can't prevent adding a Directory inside a File at compile time)
         */
    }
}
