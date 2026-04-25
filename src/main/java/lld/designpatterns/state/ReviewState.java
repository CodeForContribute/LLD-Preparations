package lld.designpatterns.state;

public class ReviewState implements DocumentState {

    @Override
    public void edit(Document doc, String content) {
        System.out.println("  ERROR: Cannot edit while in review.");
    }

    @Override
    public void submitForReview(Document doc) {
        System.out.println("  ERROR: Already in review.");
    }

    @Override
    public void approve(Document doc) {
        System.out.println("  Document approved! Ready to publish.");
        doc.setState(new ApprovedState()); // Transition!
    }

    @Override
    public void reject(Document doc) {
        System.out.println("  Document rejected. Back to draft.");
        doc.setState(new DraftState()); // Transition back!
    }

    @Override
    public void publish(Document doc) {
        System.out.println("  ERROR: Must be approved before publishing.");
    }

    @Override
    public String getStateName() {
        return "REVIEW";
    }
}
