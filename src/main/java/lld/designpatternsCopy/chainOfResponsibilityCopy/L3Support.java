package lld.designpatternsCopy.chainOfResponsibilityCopy;


public class L3Support extends SupportHandler {

    public L3Support() {
        super("L3 Support");
    }

    @Override
    public boolean canHandle(SupportTicket supportTicket) {
        return supportTicket.getPriority() == SupportTicket.Priority.HIGH;

    }

    @Override
    public void processTicket(SupportTicket supportTicket) {
        System.out.println("  [L3 Engineering] Resolved: " + supportTicket);
    }
}
