package lld.designpatternsCopy.state;

/*
 *  * ==========================================
 *   STATE PATTERN - Complete Example
 * ==========================================
 * Problem: A doc goes through states: DRAFT -> REVIEW -> PUBLISHED
 *          Each state has different rules:
 *              - DRAFT : can edit, can submit for review , can not publish
 *              - REVIEW: cannot edit, can approve or reject, can not publish directly.
 *              - PUBLISH: can not edit, cannot re-submit, is final.
 *
 * WITHOUT STATE (BAD):
 *  void publish(){
 *      if(state == DRAFT) throw "Can not publish draft";
 *      else if (state == REVIEW) { state = PUBLISHED; }
 *      else if (state == PUBLISHED) throw "Already published";
 *     }
 *   // Every method has these if-else chains. N states × M methods = N*M conditions!
 *  * WITH STATE (GOOD):
 *   void publish() { currentState.publish(this); }
 *   // Each state class handles its own logic. Clean and extensible.
 *
 * */
public interface DocumentState {
    void edit(Document document, String content);

    void submitForReview(Document document);

    void approve(Document document);

    void reject(Document document);

    void publish(Document document);

    String getStateName();
}
