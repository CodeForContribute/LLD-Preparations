package lld.designpatternsCopy.chainOfResponsibilityCopy;


/*
 * Chain of Responsibility Pattern
 *
 * Definition:
 *   - pass a request along a chain of handlers: each handler decides
 *       either to process the request or pass it to the next handler.
 *
 * WHEN TO USE IN LLD::
 *   - ATM - ₹500 dispenser -> ₹200 -> ₹100
 *   - Logging: ConsoleHandler -> FileHandler -> AlertHandler
 *   - Support: L1 -> L2 -> L3 -> Manager escalation
 *   - Auth: TokenAuth -> SessionAuth -> BasicAuth
 *   - Middleware: RateLimit -> Auth-> Logging -> Handler
 *
 * CHAIN OF RESPONSIBILITY vs DECORATOR:
 *   - CoR - handler may stop the chain(handle or Pass)
 *   - Decorator: always passes to next ( wraps behavior around)
 *
 * */
public abstract class SupportHandler {
    protected SupportHandler nextHandler;
    protected final String handlerName;

    protected SupportHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public SupportHandler setNext(SupportHandler next) {
        this.nextHandler = next;
        return next; // For chaining : l1.setNext(l2).setNext(l3)
    }

    public void handle(SupportTicket supportTicket) {
        if (canHandle(supportTicket)) {
            processTicket(supportTicket);
        } else if (nextHandler != null) {
            System.out.println("  [" + handlerName + "] Cannot handle, escalating...");
            nextHandler.handle(supportTicket);
        } else {
            System.out.println("  [END OF CHAIN] No handler found for: " + supportTicket);
        }
    }

    protected abstract boolean canHandle(SupportTicket supportTicket);

    protected abstract void processTicket(SupportTicket supportTicket);

}
