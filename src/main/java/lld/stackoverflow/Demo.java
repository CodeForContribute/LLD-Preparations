package lld.stackoverflow;

import java.util.List;

/**
 * STACK OVERFLOW / Q&A SYSTEM - Asked by: Amazon, LinkedIn, Microsoft
 *
 * APPROACH:
 * 1. Entities: User (with reputation), Question, Answer, Comment - all extend Votable
 * 2. Votable base class handles upvote/downvote with dedup (Set-based)
 * 3. Reputation system: +10 for upvote, -5 for downvote, +15 for accepted answer
 * 4. Question has tags for categorization, search by tag or title
 * 5. Only question author can accept an answer
 *
 * KEY DESIGN DECISIONS:
 * - Abstract Votable class: DRY for voting logic (shared by Question and Answer)
 * - Set<String> for voter tracking: prevents double-voting, O(1) check
 * - Switching vote: upvote removes downvote and vice versa
 * - Cannot vote on own content
 * - Reputation is on User, modified by actions on their content
 *
 * DESIGN PATTERNS: Template Method (Votable), Observer (notifications), Strategy (search)
 */
public class Demo {
    public static void main(String[] args) {
        StackOverflowService service = new StackOverflowService();
        User alice = new User("U1", "alice");
        User bob = new User("U2", "bob");
        User charlie = new User("U3", "charlie");
        service.registerUser(alice);
        service.registerUser(bob);
        service.registerUser(charlie);

        Question q1 = service.askQuestion("U1", "How to implement LRU Cache in Java?",
                "I need an O(1) get and put LRU cache implementation.", List.of("java", "cache", "data-structures"));

        Answer a1 = service.postAnswer("U2", q1.getId(),
                "Use HashMap + Doubly Linked List. HashMap for O(1) lookup, DLL for O(1) removal/insertion.");
        Answer a2 = service.postAnswer("U3", q1.getId(),
                "You can also use LinkedHashMap with accessOrder=true and override removeEldestEntry().");

        // Voting
        q1.upvote(bob);
        q1.upvote(charlie);
        a1.upvote(alice);
        a1.upvote(charlie);
        a2.upvote(alice);

        // Accept answer
        q1.acceptAnswer(a1, alice);

        service.showQuestionDetails(q1.getId());

        System.out.println("\nReputation: alice=" + alice.getReputation()
                + ", bob=" + bob.getReputation() + ", charlie=" + charlie.getReputation());

        System.out.println("\nSearch by tag 'java': " + service.searchByTag("java").size() + " results");

        // Duplicate flagging flow.
        Question q2 = service.askQuestion("U3", "LRU cache Java implementation",
                "Looking for O(1) LRU cache.", List.of("java", "cache"));
        service.flagDuplicate(q2.getId(), q1.getId());
        System.out.println("q2 isDuplicate=" + q2.isDuplicate()
                + " closed=" + q2.isClosed()
                + " pointsTo=" + q2.getDuplicateOfQuestionId());
    }
}
