package lld.designpatterns.chainofresponsibility;

public class L1Support extends SupportHandler {
    public L1Support() { super("L1 Support"); }

    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getPriority() == SupportTicket.Priority.LOW;
    }

    @Override
    protected void processTicket(SupportTicket ticket) {
        System.out.println("  [L1 Support] Resolved: " + ticket);
    }
}
