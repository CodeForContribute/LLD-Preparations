package lld.designpatternsCopy.state;

public class PublishedState implements DocumentState {
    @Override
    public void edit(Document document, String content) {
        System.out.println("  ERROR: Published doc is immutable.");
    }

    @Override
    public void submitForReview(Document document) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public void approve(Document document) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public void reject(Document document) {
        System.out.println("  ERROR: Cannot reject published doc.");
    }

    @Override
    public void publish(Document document) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public String getStateName() {
        return "PUBLISHED";
    }
}
