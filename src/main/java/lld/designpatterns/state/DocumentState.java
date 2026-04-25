package lld.designpatterns.state;

/*
 * ==========================================
 *   STATE PATTERN - Complete Example
 * ==========================================
 *
 * PROBLEM: A document goes through states: DRAFT -> REVIEW -> PUBLISHED
 *   Each state has different rules:
 *     DRAFT:     can edit, can submit for review, cannot publish
 *     REVIEW:    cannot edit, can approve or reject, cannot publish directly
 *     PUBLISHED: cannot edit, cannot re-submit, is final
 *
 * WITHOUT STATE (BAD):
 *   void publish() {
 *     if (state == DRAFT) throw "Cannot publish draft";
 *     else if (state == REVIEW) { state = PUBLISHED; }
 *     else if (state == PUBLISHED) throw "Already published";
 *   }
 *   // Every method has these if-else chains. N states × M methods = N*M conditions!
 *
 * WITH STATE (GOOD):
 *   void publish() { currentState.publish(this); }
 *   // Each state class handles its own logic. Clean and extensible.
 *
 * STEP 1: Define the State interface
 */
public interface DocumentState {
    void edit(Document doc, String content);

    void submitForReview(Document doc);

    void approve(Document doc);

    void reject(Document doc);

    void publish(Document doc);

    String getStateName();
}
