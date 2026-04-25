package lld.designpatterns.state;

public class PublishedState implements DocumentState {

    @Override
    public void edit(Document doc, String c) {
        System.out.println("  ERROR: Published doc is immutable.");
    }

    @Override
    public void submitForReview(Document doc) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public void approve(Document doc) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public void reject(Document doc) {
        System.out.println("  ERROR: Cannot reject published doc.");
    }

    @Override
    public void publish(Document doc) {
        System.out.println("  ERROR: Already published.");
    }

    @Override
    public String getStateName() {
        return "PUBLISHED";
    }
}
