package lld.designpatterns.chainofresponsibility;

public class SupportTicket {
    public enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

    private final String id;
    private final String issue;
    private final Priority priority;

    public SupportTicket(String id, String issue, Priority priority) {
        this.id = id;
        this.issue = issue;
        this.priority = priority;
    }

    public String getId() { return id; }
    public String getIssue() { return issue; }
    public Priority getPriority() { return priority; }

    @Override
    public String toString() { return id + " [" + priority + "]: " + issue; }
}
