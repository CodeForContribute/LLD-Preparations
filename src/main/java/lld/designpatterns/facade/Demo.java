package lld.designpatterns.facade;

public class Demo {
    public static void main(String[] args) {
        System.out.println("═══ Without Facade (complex!) ═══");
        CPU cpu = new CPU();
        Memory memory = new Memory();
        HardDrive hd = new HardDrive();
        // Client must know the exact sequence and details!
        cpu.freeze();
        byte[] data = hd.read(0, 512);
        memory.load(0x7C00, data);
        cpu.jump(0x7C00);
        cpu.execute();

        System.out.println("\n═══ With Facade (simple!) ═══");
        ComputerFacade computer = new ComputerFacade();
        computer.start();   // One call does it all!

        System.out.println();
        computer.shutdown();

        /*
         * KEY INSIGHTS:
         * 1. Facade SIMPLIFIES - doesn't add new functionality
         * 2. Client doesn't need to know about CPU, Memory, HardDrive
         * 3. Subsystem classes still accessible if needed (not hidden)
         * 4. Reduces coupling between client and subsystem
         * 5. Perfect for wrapping legacy systems or complex APIs
         *
         * vs Adapter: Adapter makes one interface compatible with another
         *             Facade simplifies an ENTIRE subsystem
         * vs Mediator: Mediator manages communication BETWEEN subsystem parts
         *              Facade simplifies access FROM outside
         *
         * Common in LLD: service layers are facades over repositories/DAOs
         */
    }
}
