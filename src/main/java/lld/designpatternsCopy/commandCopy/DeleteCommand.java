package lld.designpatternsCopy.commandCopy;

public class DeleteCommand implements Command {
    private final TextEditor editor;
    private final int position;
    private final int length;
    private String deletedText; // Store for undo!

    public DeleteCommand(TextEditor editor, int position, int length) {
        this.editor = editor;
        this.position = position;
        this.length = length;
    }

    @Override
    public void execute() {
        // Save what we're about to delete (needed for undo)
        deletedText = editor.getContent().substring(position, position + length);
        editor.delete(position, length);
    }

    @Override
    public void undo() {
        // Undo delete = re-insert the deleted text
        editor.insert(position, deletedText);
    }

    @Override
    public String getDescription() {
        return "Delete " + length + " chars at " + position;
    }
}