package lld.designpatterns.command;

/**
 * ═══════════════════════════════════════════════════════════════
 *                    COMMAND PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Encapsulate a request as an object, allowing you to
 *   parameterize, queue, log, and undo/redo operations.
 *
 * WHEN TO USE IN LLD:
 *   - Undo/Redo functionality (text editor, drawing app)
 *   - Transaction logging (database operations)
 *   - Macro recording (sequence of commands)
 *   - Task queuing (execute later)
 *   - Remote control (decouple button from action)
 *
 * THIS EXAMPLE: Text Editor with Undo/Redo
 */
public interface Command {
    void execute();
    void undo();
    String getDescription();
}
