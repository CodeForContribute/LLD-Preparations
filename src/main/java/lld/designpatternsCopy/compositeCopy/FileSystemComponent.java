package lld.designpatternsCopy.compositeCopy;

/*
 * COMPOSITE PATTERN
 * Intent: Compose objects into TREE structures to represent part-whole hierarchies.
 * Lets clients treat individual objects and compositions of objects UNIFORMLY.
 *
 * The key insight: a Folder and a File should be treated the same way.
 * folder.getSize() -> sums all children recursively.
 * file.getSize() -> returns its own size
 * Client does not care which one it has !
 *
 * Structure:
 *   Component ( this interface )
 *       -> Leaf(file) - has no children
 *       -> Composite ( Directory) - contains children - which can be Leaf or Composite
 *
 * Real - world example
 *   - File Systems - files , folders
 *   - UI components ( Button Vs Panel containing Buttons)
 *   - Organization charts - Employee Vs Department
 *   - HTML DOM ( elements containing elements )
 *   - Menu systems ( MenuItem Vs SubMenu)
 *
 * */
public interface FileSystemComponent {
    String getName();

    long getSize();

    void display(String indent);
}
