package lld.designpatternsCopy.state;


// STEP 3: Context class delegates ALL behavior to current state
public class Document {

    private String documentId;
    private String title;
    private String content;
    private DocumentState state;

    public Document(String title) {
        this.title = title;
        this.content = "";
        this.state = new DraftState(); // initial state
    }

    // All methods delegate to state - no if-else anywhere!
    public void edit(String content) {
        state.edit(this, content);
    }

    public void submitForReview() {
        state.submitForReview(this);
    }

    public void approve() {
        state.approve(this);
    }

    public void reject() {
        state.reject(this);
    }

    public void publish() {
        state.publish(this);
    }

    // State management ( package-private for state classes)
    void setState(DocumentState documentState) {
        this.state = documentState;
    }

    public String getStateName() {
        return state.getStateName();
    }

    public String getTitle() {
        return title;
    }

    public void setContent(String content){
        this.content = content;
    }

}
