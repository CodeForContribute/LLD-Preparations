package lld.designpatternsCopy.chainOfResponsibilityCopy;


public class L1Support extends SupportHandler {
    public L1Support() {
        super("L1 Support");
    }

    @Override
    protected boolean canHandle(SupportTicket supportTicket) {
        return supportTicket.getPriority() == SupportTicket.Priority.LOW;
    }

    @Override
    protected void processTicket(SupportTicket supportTicket) {
        System.out.println(" [L1 Support] Resolved: " + supportTicket);
    }
}
