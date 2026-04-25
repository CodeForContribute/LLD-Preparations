package lld.designpatternsCopy.chainOfResponsibilityCopy;


public class L2Support extends SupportHandler {
    public L2Support() {
        super("L2 Support");
    }

    @Override
    protected boolean canHandle(SupportTicket supportTicket) {
        return supportTicket.getPriority() == SupportTicket.Priority.MEDIUM;
    }

    @Override
    protected void processTicket(SupportTicket supportTicket) {
        System.out.println("  [L2 Support] Resolved: " + supportTicket);
    }
}
