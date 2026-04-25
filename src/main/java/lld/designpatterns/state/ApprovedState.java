package lld.designpatterns.state;

public class ApprovedState implements DocumentState {

    @Override
    public void edit(Document doc, String content) {
        System.out.println("  ERROR: Cannot edit approved document. Reject first.");
    }

    @Override
    public void submitForReview(Document doc) {
        System.out.println("  ERROR: Already approved.");
    }

    @Override
    public void approve(Document doc) {
        System.out.println("  ERROR: Already approved.");
    }

    @Override
    public void reject(Document doc) {
        System.out.println("  Approved document rejected. Back to draft.");
        doc.setState(new DraftState());
    }

    @Override
    public void publish(Document doc) {
        System.out.println("  Document PUBLISHED!");
        doc.setState(new PublishedState()); // Final transition
    }

    @Override
    public String getStateName() {
        return "APPROVED";
    }
}
