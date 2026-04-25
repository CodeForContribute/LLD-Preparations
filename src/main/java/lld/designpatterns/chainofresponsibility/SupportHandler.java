package lld.designpatterns.chainofresponsibility;

/**
 * ═══════════════════════════════════════════════════════════════
 *              CHAIN OF RESPONSIBILITY PATTERN
 * ═══════════════════════════════════════════════════════════════
 *
 * DEFINITION:
 *   Pass a request along a chain of handlers. Each handler decides
 *   either to process the request or pass it to the next handler.
 *
 * WHEN TO USE IN LLD:
 *   - ATM: $100 dispenser -> $50 -> $20 -> $10
 *   - Logging: ConsoleHandler -> FileHandler -> AlertHandler
 *   - Support: L1 -> L2 -> L3 -> Manager escalation
 *   - Auth: TokenAuth -> SessionAuth -> BasicAuth
 *   - Middleware: RateLimit -> Auth -> Logging -> Handler
 *
 * CHAIN OF RESPONSIBILITY vs DECORATOR:
 *   - CoR: handler may STOP the chain (handle OR pass)
 *   - Decorator: always passes to next (wraps behavior around)
 */
public abstract class SupportHandler {
    protected SupportHandler nextHandler;
    protected final String handlerName;

    protected SupportHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public SupportHandler setNext(SupportHandler next) {
        this.nextHandler = next;
        return next; // For chaining: l1.setNext(l2).setNext(l3)
    }

    public void handle(SupportTicket ticket) {
        if (canHandle(ticket)) {
            processTicket(ticket);
        } else if (nextHandler != null) {
            System.out.println("  [" + handlerName + "] Cannot handle, escalating...");
            nextHandler.handle(ticket);
        } else {
            System.out.println("  [END OF CHAIN] No handler found for: " + ticket);
        }
    }

    protected abstract boolean canHandle(SupportTicket ticket);
    protected abstract void processTicket(SupportTicket ticket);
}
