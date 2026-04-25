package lld.designpatterns.chainofresponsibility;

public class L3Support extends SupportHandler {
    public L3Support() { super("L3 Engineering"); }

    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getPriority() == SupportTicket.Priority.HIGH;
    }

    @Override
    protected void processTicket(SupportTicket ticket) {
        System.out.println("  [L3 Engineering] Resolved: " + ticket);
    }
}
