package lld.designpatternsCopy.state;


// STEP 2: Each state class defines behavior for THAT state only
public class DraftState implements DocumentState {

    @Override
    public void edit(Document doc, String content) {
        doc.setContent(content);
        System.out.println("  Document edited in DRAFT state");
    }

    @Override
    public void submitForReview(Document doc) {
        System.out.println("  Document submitted for review");
        doc.setState(new ReviewState()); // Transition!
    }

    @Override
    public void approve(Document doc) {
        System.out.println("  ERROR: Cannot approve a draft. Submit for review first.");
    }

    @Override
    public void reject(Document doc) {
        System.out.println("  ERROR: Cannot reject a draft. Submit for review first.");
    }


    @Override
    public void publish(Document doc) {
        System.out.println("  ERROR: Cannot publish a draft. Must be reviewed first.");
    }

    @Override
    public String getStateName() {
        return "DRAFT";

    }
}
