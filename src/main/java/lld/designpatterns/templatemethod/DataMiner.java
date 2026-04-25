package lld.designpatterns.templatemethod;

/*
 * TEMPLATE METHOD PATTERN
 * =======================
 * Intent: Define the SKELETON of an algorithm in a superclass,
 *         letting subclasses override specific steps without
 *         changing the algorithm's structure.
 *
 * Think of it like a recipe:
 *   The recipe (template) says: 1) prep ingredients, 2) cook, 3) plate, 4) serve
 *   Different chefs (subclasses) prep/cook differently, but the ORDER is fixed.
 *
 * Hollywood Principle: "Don't call us, we'll call you"
 *   - The SUPERCLASS calls subclass methods, not the other way around
 *   - The framework controls the flow, subclasses just fill in the blanks
 *
 * Real-world examples:
 *   - JUnit: @Before -> @Test -> @After (you override the steps)
 *   - Spring: Filter -> DispatcherServlet -> Controller -> ViewResolver
 *   - Java I/O: InputStream.read(byte[]) calls abstract read()
 *   - Servlet: HttpServlet.service() calls doGet()/doPost()
 */
public abstract class DataMiner {

    // THE TEMPLATE METHOD - defines the algorithm skeleton
    // Final so subclasses can't change the structure!
    public final void mine(String path) {
        openFile(path);
        String rawData = extractData();
        Object parsedData = parseData(rawData);
        analyzeData(parsedData);   // Hook: has default, can be overridden
        sendReport();              // Hook: has default, can be overridden
        closeFile();
    }

    // ABSTRACT STEPS - subclasses MUST implement these
    protected abstract void openFile(String path);
    protected abstract String extractData();
    protected abstract Object parseData(String rawData);
    protected abstract void closeFile();

    // HOOKS - optional overrides with sensible defaults
    protected void analyzeData(Object data) {
        System.out.println("    [Analyze] Running standard statistical analysis...");
    }

    protected void sendReport() {
        System.out.println("    [Report] Sending analysis report via email...");
    }
}
