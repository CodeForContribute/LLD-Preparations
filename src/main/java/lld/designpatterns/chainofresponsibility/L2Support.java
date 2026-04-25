package lld.designpatterns.chainofresponsibility;

public class L2Support extends SupportHandler {
    public L2Support() { super("L2 Support"); }

    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getPriority() == SupportTicket.Priority.MEDIUM;
    }

    @Override
    protected void processTicket(SupportTicket ticket) {
        System.out.println("  [L2 Support] Resolved: " + ticket);
    }
}
