package lld.designpatterns.facade;

// THE FACADE - simplifies the complex boot-up process
// Client just calls start() instead of managing CPU, Memory, HardDrive individually
public class ComputerFacade {
    private static final long BOOT_ADDRESS = 0x7C00;
    private static final long BOOT_SECTOR = 0;
    private static final int SECTOR_SIZE = 512;

    private final CPU cpu;
    private final Memory memory;
    private final HardDrive hardDrive;

    public ComputerFacade() {
        this.cpu = new CPU();
        this.memory = new Memory();
        this.hardDrive = new HardDrive();
    }

    // Simple interface hiding complex subsystem interactions
    public void start() {
        System.out.println("  [Facade] Starting computer...");
        cpu.freeze();
        byte[] bootData = hardDrive.read(BOOT_SECTOR, SECTOR_SIZE);
        memory.load(BOOT_ADDRESS, bootData);
        cpu.jump(BOOT_ADDRESS);
        cpu.execute();
        System.out.println("  [Facade] Computer started successfully!");
    }

    public void shutdown() {
        System.out.println("  [Facade] Shutting down...");
        memory.free(BOOT_ADDRESS);
        cpu.freeze();
        System.out.println("  [Facade] Computer shut down.");
    }
}
