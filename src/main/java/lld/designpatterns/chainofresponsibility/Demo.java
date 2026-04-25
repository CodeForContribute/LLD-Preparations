package lld.designpatterns.chainofresponsibility;

public class Demo {
    public static void main(String[] args) {
        // Build the chain: L1 -> L2 -> L3 -> Manager
        SupportHandler l1 = new L1Support();
        l1.setNext(new L2Support())
          .setNext(new L3Support())
          .setNext(new ManagerEscalation());

        System.out.println("═══ LOW priority ═══");
        l1.handle(new SupportTicket("T1", "Password reset", SupportTicket.Priority.LOW));

        System.out.println("\n═══ MEDIUM priority ═══");
        l1.handle(new SupportTicket("T2", "Feature not working", SupportTicket.Priority.MEDIUM));

        System.out.println("\n═══ HIGH priority ═══");
        l1.handle(new SupportTicket("T3", "Data corruption", SupportTicket.Priority.HIGH));

        System.out.println("\n═══ CRITICAL priority ═══");
        l1.handle(new SupportTicket("T4", "System down!", SupportTicket.Priority.CRITICAL));

        /*
         * NOTICE: Each handler only knows about its own responsibility.
         * L1 doesn't know L3 exists. Adding L1.5 between L1 and L2?
         * Just insert it in the chain. Zero changes to existing handlers.
         */
    }
}
