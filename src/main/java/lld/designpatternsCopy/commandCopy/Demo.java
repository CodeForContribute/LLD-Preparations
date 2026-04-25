package lld.designpatternsCopy.commandCopy;

public class Demo {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CommandHistory history = new CommandHistory();

        System.out.println("===== Building text with commands ====");
        history.executeCommand(new InsertCommand(editor, 0, "Hello"));
        System.out.println(" Editor: " + editor);

        history.executeCommand(new InsertCommand(editor, 5, " World"));
        System.out.println(" Editor: " + editor);

        history.executeCommand(new InsertCommand(editor, 11, " !"));
        System.out.println(" Editor: " + editor);

        System.out.println("\n===== Undo ( 3 times) =====");
        history.undo();
        System.out.println("  Editor: " + editor);
        history.undo();
        System.out.println("  Editor: " + editor);
        history.undo();
        System.out.println("  Editor: " + editor);

        System.out.println("\n==== Redo ( 2 times ) ====");
        history.redo();
        System.out.println(" Editor: " + editor);
        history.redo();
        System.out.println(" Editor: " + editor);

        System.out.println("\n === Delete + Undo ==== ");
        history.executeCommand(new DeleteCommand(editor, 0, 5));
        System.out.println(" Editor: " + editor);
        history.undo();// Undo delete - "Hello reappears"
        System.out.println(" Editor: " + editor);

        /*
         * KEY INSIGHTS
         * 1. Each action is an object ( Command) - can be stored,queued, logged
         * 2. Commands store enough state to undo themselves
         * 3. History is just 2 stacks : undo and redo
         * 4. New Command types : just implement Command interface
         * 5. This is how every text editor, photoshop, IDE undo works
         * */

    }
}
