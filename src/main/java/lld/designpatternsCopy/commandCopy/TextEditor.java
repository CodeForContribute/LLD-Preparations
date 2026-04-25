package lld.designpatternsCopy.commandCopy;

// The receiver - the actual object being manipulated
public class TextEditor {
    private final StringBuilder content = new StringBuilder();

    public void insert(int position, String text) {
        content.insert(position, text);
    }

    public void delete(int position, int length) {
        content.delete(position, position + length);
    }

    public String getContent() {
        return content.toString();
    }

    public int length() {
        return content.length();
    }

    @Override
    public String toString() {
        return "TextEditor{" +
                "content=" + content +
                '}';
    }
}
