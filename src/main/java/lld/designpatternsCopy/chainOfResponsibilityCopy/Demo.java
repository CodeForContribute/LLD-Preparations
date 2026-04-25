package lld.designpatternsCopy.chainOfResponsibilityCopy;

public class Demo {
    public static void main(String[] args) {
        // build the chain : L1 -> L2 -> L3 -> Manager
        SupportHandler l1SupportHandler = new L1Support();
        SupportHandler l2supportHandler = l1SupportHandler.setNext(new L2Support());
        SupportHandler l3supportHandler = l2supportHandler.setNext(new L3Support());
        SupportHandler managerSupportHandler = l3supportHandler.setNext(new ManagerEscalation());
        System.out.println("===== LOW Priority ==== ");
        l1SupportHandler.handle(new SupportTicket("T1", "Password reset", SupportTicket.Priority.LOW));

        System.out.println("\n═══ MEDIUM priority ═══");
        l2supportHandler.handle(new SupportTicket("T2", "Feature not working", SupportTicket.Priority.MEDIUM));

        System.out.println("\n═══ HIGH priority ═══");
        l3supportHandler.handle(new SupportTicket("T3", "Data corruption", SupportTicket.Priority.HIGH));

        System.out.println("\n═══ CRITICAL priority ═══");
        managerSupportHandler.handle(new SupportTicket("T4", "System down!", SupportTicket.Priority.CRITICAL));

        /*
         * NOTICE: Each handler only knows about its own responsibility.
         * L1 doesn't know L3 exists. Adding L1.5 between L1 and L2?
         * Just insert it in the chain. Zero changes to existing handlers.
         */
    }
}
