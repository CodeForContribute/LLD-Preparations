package lld.designpatterns.facade;

// Subsystem class 2
public class Memory {
    public void load(long position, byte[] data) {
        System.out.println("    Memory: Loading " + data.length + " bytes at address 0x" + Long.toHexString(position));
    }

    public void free(long position) {
        System.out.println("    Memory: Freeing memory at address 0x" + Long.toHexString(position));
    }
}
