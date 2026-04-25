package lld.designpatternsCopy.commandCopy;

/*
 * Definition:
 *   Encapsulate a request as an object, allowing u to parameterize, queue, log
 *   and undo/redo operations
 *
 * WHEN TO USE IN LLD:
 *   - Undo/Redo functionality ( text editor, drawing app)
 *   - Transaction logging ( database operations)
 *   - Macro recording ( sequence of commands)
 *   - Task Queuing ( execute later)
 *   - Remote control ( decouple button from action)
 *
 *
 * this example - Text editor with undo/redo
 *
 * */
public interface Command {

    void execute();

    void undo();

    String getDescription();
}
