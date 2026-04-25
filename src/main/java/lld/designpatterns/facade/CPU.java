package lld.designpatterns.facade;

/*
 * FACADE PATTERN
 * ==============
 * Intent: Provide a SIMPLIFIED interface to a complex subsystem.
 *         The facade doesn't add new functionality - it just makes
 *         the existing system easier to use.
 *
 * Think of it like a hotel concierge:
 *   You say "I want dinner reservations"
 *   Concierge handles: checking availability, making reservation,
 *   arranging transport, confirming dietary needs...
 *   You didn't need to know about any of those subsystems!
 *
 * Real-world examples:
 *   - SLF4J / Log4j - simple logging facade over complex logging systems
 *   - Spring's JdbcTemplate - facade over raw JDBC
 *   - javax.faces.context.FacesContext - facade for JSF
 *   - Any SDK client (AWS SDK, Stripe API) - facade over HTTP calls
 */

// Subsystem class 1
public class CPU {
    public void freeze() {
        System.out.println("    CPU: Freezing processor...");
    }

    public void jump(long position) {
        System.out.println("    CPU: Jumping to address 0x" + Long.toHexString(position));
    }

    public void execute() {
        System.out.println("    CPU: Executing instructions...");
    }
}
