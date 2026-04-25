package lld.designpatterns.chainofresponsibility;

public class ManagerEscalation extends SupportHandler {
    public ManagerEscalation() { super("Manager"); }

    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return true; // Manager handles everything that reaches here
    }

    @Override
    protected void processTicket(SupportTicket ticket) {
        System.out.println("  [MANAGER ESCALATION] Critical issue: " + ticket);
    }
}
