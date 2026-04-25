package lld.designpatterns.command;

public class InsertCommand implements Command {
    private final TextEditor editor;
    private final int position;
    private final String text;

    public InsertCommand(TextEditor editor, int position, String text) {
        this.editor = editor;
        this.position = position;
        this.text = text;
    }

    @Override
    public void execute() {
        editor.insert(position, text);
    }

    @Override
    public void undo() {
        // Undo insert = delete the same text at the same position
        editor.delete(position, text.length());
    }

    @Override
    public String getDescription() {
        return "Insert '" + text + "' at " + position;
    }
}
