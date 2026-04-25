package lld.designpatternsCopy.state;

import javax.print.Doc;

/**
 * ═══════════════════════════════════════════════════════════════
 * STATE PATTERN
 * ═══════════════════════════════════════════════════════════════
 * <p>
 * DEFINITION:
 * Allow an object to alter its behavior when its internal state
 * changes. The object will appear to change its class.
 * <p>
 * STATE vs STRATEGY:
 * - Strategy: CLIENT chooses which algorithm to use
 * - State: OBJECT transitions between states internally
 * - Strategy: algorithms are independent of each other
 * - State: states know about each other (they trigger transitions)
 * <p>
 * IDENTIFICATION IN INTERVIEWS:
 * - "Object behaves differently based on its state"
 * - ATM: Idle -> CardInserted -> Authenticated
 * - Vending Machine: Ready -> Selected -> Dispensing
 * - Order: Placed -> Confirmed -> Shipped -> Delivered
 * - Document: Draft -> Review -> Approved -> Published
 * <p>
 * BENEFITS:
 * ✓ Eliminates massive switch/if-else on state
 * ✓ Each state is a single class (Single Responsibility)
 * ✓ Adding new states doesn't change existing state classes
 * ✓ State transitions are explicit and traceable
 * <p>
 * LLD PROBLEMS THAT USE THIS:
 * - ATM Machine (the classic!)
 * - Vending Machine
 * - Order management (any e-commerce)
 * - Document workflow
 * - Elevator (moving/idle/maintenance)
 */
public class Demo {
    public static void main(String[] args) {
        Document document = new Document("Design Patterns Guide");
        System.out.println("═══ State: " + document.getStateName() + " ═══");
        document.edit("Initial content about design patterns");
        document.publish();
        document.submitForReview();// DRAFT -> REVIEW

        System.out.println("\n═══ State: " + document.getStateName() + " ═══");
        document.edit("Try to edit");  // ERROR: can't edit in review
        document.reject(); // REVIEW -> DRAFT

        System.out.println("\n═══ State: " + document.getStateName() + " ═══");
        document.edit("Improved content after feedback");
        document.submitForReview();    // DRAFT -> REVIEW
        document.approve(); // REVIEW -> APPROVED

        System.out.println("\n═══ State: " + document.getStateName() + " ═══");
        document.publish(); // APPROVED -> PUBLISHED

        System.out.println("\n═══ State: " + document.getStateName() + " ═══");
        document.edit("Try to modify"); // ERROR: published is immutable

        /*
         * NOTICE:
         * - Document class has ZERO if-else statements
         * - Each state only defines behavior relevant to itself
         * - Transitions are explicit: DraftState creates ReviewState
         * - Adding a "SCHEDULED" state: new class, update transitions, done
         */
    }

}
