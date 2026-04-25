package lld.designpatterns.adapter;

/*
 * ADAPTER PATTERN
 * ===============
 * Intent: Convert the interface of a class into another interface clients expect.
 *         Lets classes work together that couldn't otherwise because of
 *         incompatible interfaces.
 *
 * Think of it like a power adapter:
 *   Your laptop has a US plug (your interface)
 *   The wall has a EU socket (the incompatible interface)
 *   The adapter converts one to the other - no rewiring needed!
 *
 * When to use:
 *   - Integrating legacy code with new systems
 *   - Using third-party libraries with different interfaces
 *   - Making unrelated classes work together
 *
 * Real-world examples:
 *   - java.util.Arrays.asList() - adapts array to List interface
 *   - java.io.InputStreamReader - adapts InputStream to Reader
 *   - Spring HandlerAdapter - adapts various handler types to servlet
 *   - JDBC drivers - adapt database protocols to JDBC interface
 */
public interface MediaPlayer {
    void play(String filename);
}
