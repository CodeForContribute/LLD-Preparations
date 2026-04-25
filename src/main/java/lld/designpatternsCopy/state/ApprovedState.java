package lld.designpatternsCopy.state;

public class ApprovedState implements DocumentState {

    @Override
    public void edit(Document document, String content) {
        System.out.println("  ERROR: Cannot edit approved document. Reject first.");
    }

    @Override
    public void submitForReview(Document document) {
        System.out.println("  ERROR: Already approved.");
    }

    @Override
    public void approve(Document document) {
        System.out.println("  ERROR: Already approved.");
    }

    @Override
    public void reject(Document document) {
        System.out.println("  Approved document rejected. Back to draft.");
        document.setState(new DraftState());
    }

    @Override
    public void publish(Document document) {
        System.out.println("  Document PUBLISHED!");
        document.setState(new PublishedState());
    }

    @Override
    public String getStateName() {
        return "APPROVED";
    }
}
