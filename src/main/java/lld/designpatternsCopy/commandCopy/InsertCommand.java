package lld.designpatternsCopy.commandCopy;

public class InsertCommand implements Command {
    private final TextEditor textEditor;
    private final int position;
    private final String text;

    public InsertCommand(TextEditor textEditor, int position, String text) {
        this.textEditor = textEditor;
        this.position = position;
        this.text = text;
    }

    @Override
    public void execute() {
        this.textEditor.insert(position, text);
    }

    @Override
    public void undo() {
        // Undo insert - delete the same text at the same position
        this.textEditor.delete(position, text.length());
    }

    @Override
    public String getDescription() {
        return "Insert ' " + text + " ' at " + position;
    }
}
