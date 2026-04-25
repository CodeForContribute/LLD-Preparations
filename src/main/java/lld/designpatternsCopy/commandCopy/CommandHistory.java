package lld.designpatternsCopy.commandCopy;

import java.util.Stack;

// The Invoker - executes commands and manages undo/redo stacks
public class CommandHistory {
    private final Stack<Command> undoStack = new Stack<>();
    private final Stack<Command> redoStack = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();// new action invalidates redo history
        System.out.println(" Executed: " + command.getDescription());
    }

    public void undo() {
        // check if there is an action saved to be undone
        if (undoStack.isEmpty()) {
            System.out.println(" Nothing to undo !");
            return;
        }
        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
        System.out.println(" Undid: " + command.getDescription());
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println(" Nothing to redo !");
            return;
        }
        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        System.out.println(" Redid: " + command.getDescription());
    }
}
