package lld.designpatternsCopy.chainOfResponsibilityCopy;


public class ManagerEscalation extends SupportHandler {

    public ManagerEscalation() {
        super("ManagerEscalation");
    }

    @Override
    protected boolean canHandle(SupportTicket supportTicket) {
        return true; // manager can handle anything
    }

    @Override
    protected void processTicket(SupportTicket supportTicket) {
        System.out.println("  [MANAGER ESCALATION] Critical issue: " + supportTicket);
    }
}
