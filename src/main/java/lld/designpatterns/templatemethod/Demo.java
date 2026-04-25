package lld.designpatterns.templatemethod;

public class Demo {
    public static void main(String[] args) {
        System.out.println("═══ CSV Data Mining ═══");
        DataMiner csvMiner = new CSVDataMiner();
        csvMiner.mine("data/sales.csv");

        System.out.println("\n═══ JSON Data Mining ═══");
        DataMiner jsonMiner = new JSONDataMiner();
        jsonMiner.mine("data/users.json");

        System.out.println("\n═══ PDF Data Mining ═══");
        DataMiner pdfMiner = new PDFDataMiner();
        pdfMiner.mine("data/report.pdf");

        /*
         * KEY INSIGHTS:
         * 1. Superclass defines the algorithm structure (the skeleton)
         * 2. Subclasses override SPECIFIC STEPS without changing the order
         * 3. Hollywood Principle: "Don't call us, we'll call you"
         *    - The superclass calls subclass methods, not vice versa
         * 4. "Hooks" = optional steps with defaults that subclasses CAN override
         * 5. Template method is final - subclasses can't change the algorithm
         *
         * vs Strategy Pattern:
         *   Template Method = inheritance (IS-A), changes PARTS of algorithm
         *   Strategy        = composition (HAS-A), swaps ENTIRE algorithm
         *
         * Used EVERYWHERE in frameworks:
         *   - JUnit: @Before -> @Test -> @After
         *   - Spring: request lifecycle, bean initialization
         *   - Servlet: HttpServlet.service() -> doGet()/doPost()
         *   - Java I/O: InputStream.read(byte[]) -> abstract read()
         */
    }
}
