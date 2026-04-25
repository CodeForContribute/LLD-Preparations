package lld.designpatternsCopy.adapterCopy;

/*
 * ADAPTER PATTERN
 *
 * Intent: Convert the interface of a class into another interface client expect.
 *          Lets classes work together that couldn't otherwise because of incompatible interfaces.
 *
 * Think of it like a power adapter:
 * your laptop has a US plug( ur interface)
 * The wall has an EU socket( the incompatible interface)
 * The adapter converts one to the other - no rewiring needed!
 *
 * When to use :
 *   - Integrating legacy code with new systems.
 *   - Using third-party libs with different interfaces.
 *   - Making unrelated classes work together.
 *
 * */
public interface MediaPlayer {
    public void play(String filename);
}
