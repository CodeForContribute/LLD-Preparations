package lld.stackoverflow;

import java.util.*;

public class Question extends Votable {
    private final String title;
    private final List<String> tags;
    private final List<Answer> answers;
    private Answer acceptedAnswer;
    private boolean closed;
    /** When non-null this question is flagged as a duplicate of the referenced one. */
    private String duplicateOfQuestionId;

    public Question(String id, User author, String title, String content, List<String> tags) {
        super(id, author, content);
        this.title = title;
        this.tags = new ArrayList<>(tags);
        this.answers = new ArrayList<>();
        this.closed = false;
    }

    public void markAsDuplicateOf(String otherQuestionId) {
        this.duplicateOfQuestionId = otherQuestionId;
        this.closed = true;
    }

    public String getDuplicateOfQuestionId() { return duplicateOfQuestionId; }
    public boolean isDuplicate() { return duplicateOfQuestionId != null; }

    public void addAnswer(Answer answer) {
        answers.add(answer);
        answer.getAuthor().addReputation(5); // rep for answering
    }

    public void acceptAnswer(Answer answer, User acceptor) {
        if (!acceptor.getId().equals(getAuthor().getId())) {
            System.out.println("Only question author can accept an answer");
            return;
        }
        this.acceptedAnswer = answer;
        answer.getAuthor().addReputation(15); // rep for accepted answer
        System.out.println("Answer by " + answer.getAuthor().getUsername() + " accepted!");
    }

    public String getTitle() { return title; }
    public List<String> getTags() { return tags; }
    public List<Answer> getAnswers() { return answers; }
    public Answer getAcceptedAnswer() { return acceptedAnswer; }
    public boolean isClosed() { return closed; }
    public void close() { closed = true; }
}
