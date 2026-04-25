package lld.designpatternsCopy.state;



public class ReviewState implements DocumentState {
    @Override
    public void edit(Document document, String content) {
        System.out.println("  ERROR: Cannot edit while in review.");
    }

    @Override
    public void submitForReview(Document document) {
        System.out.println("  ERROR: Already in review.");
    }

    @Override
    public void approve(Document document) {
        System.out.println("  Document approved! Ready to publish.");
        document.setState(new ApprovedState()); // Transition!
    }

    @Override
    public void reject(Document document) {
        System.out.println("  Document rejected. Back to draft.");
        document.setState(new DraftState()); // Transition back!
    }

    @Override
    public void publish(Document document) {
        System.out.println("  ERROR: Must be approved before publishing.");
    }

    @Override
    public String getStateName() {
        return "REVIEW";
    }
}
