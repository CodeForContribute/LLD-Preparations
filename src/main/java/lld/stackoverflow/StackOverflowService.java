package lld.stackoverflow;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class StackOverflowService {
    private final Map<String, User> users = new java.util.concurrent.ConcurrentHashMap<>();
    private final Map<String, Question> questions = java.util.Collections.synchronizedMap(new LinkedHashMap<>());
    private final AtomicInteger idCounter = new AtomicInteger(0);

    public void registerUser(User user) { users.put(user.getId(), user); }

    private String nextId(String prefix) { return prefix + "-" + idCounter.incrementAndGet(); }

    public Question askQuestion(String userId, String title, String content, List<String> tags) {
        User user = users.get(userId);
        Question q = new Question(nextId("Q"), user, title, content, tags);
        questions.put(q.getId(), q);
        System.out.println(user.getUsername() + " asked: \"" + title + "\" [" + String.join(", ", tags) + "]");
        return q;
    }

    public Answer postAnswer(String userId, String questionId, String content) {
        User user = users.get(userId);
        Question q = questions.get(questionId);
        Answer answer = new Answer(nextId("A"), user, content);
        q.addAnswer(answer);
        System.out.println(user.getUsername() + " answered Q: \"" + q.getTitle() + "\"");
        return answer;
    }

    public List<Question> searchByTag(String tag) {
        return questions.values().stream()
                .filter(q -> q.getTags().contains(tag))
                .collect(Collectors.toList());
    }

    public List<Question> searchByTitle(String keyword) {
        return questions.values().stream()
                .filter(q -> q.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    /** Moderator flow: mark questionId as a duplicate of originalId. */
    public void flagDuplicate(String questionId, String originalId) {
        Question q = questions.get(questionId);
        Question original = questions.get(originalId);
        if (q == null || original == null) throw new IllegalArgumentException("Unknown question id");
        q.markAsDuplicateOf(originalId);
        System.out.println("Flagged " + questionId + " as duplicate of " + originalId
                + " ('" + original.getTitle() + "')");
    }

    public void showQuestionDetails(String questionId) {
        Question q = questions.get(questionId);
        System.out.println("\n--- " + q.getTitle() + " (score: " + q.getScore() + ") ---");
        System.out.println("by " + q.getAuthor().getUsername() + " | Tags: " + q.getTags());
        System.out.println(q.getContent());
        System.out.println("Answers (" + q.getAnswers().size() + "):");
        for (Answer a : q.getAnswers()) {
            String accepted = a == q.getAcceptedAnswer() ? " [ACCEPTED]" : "";
            System.out.println("  " + a.getAuthor().getUsername() + " (score: " + a.getScore() + ")" + accepted);
            System.out.println("  " + a.getContent());
        }
    }
}
