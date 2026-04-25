package lld.designpatterns.templatemethod;

public class JSONDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("    [JSON] Opening file: " + path);
    }

    @Override
    protected String extractData() {
        System.out.println("    [JSON] Extracting JSON objects...");
        return "{\"users\": [{\"name\": \"Alice\"}, {\"name\": \"Bob\"}]}";
    }

    @Override
    protected Object parseData(String rawData) {
        // Simulating JSON parsing
        System.out.println("    [JSON] Parsing JSON fields and nested objects");
        return rawData;
    }

    @Override
    protected void closeFile() {
        System.out.println("    [JSON] Closing JSON stream reader");
    }

    // Override a hook to customize behavior
    @Override
    protected void analyzeData(Object data) {
        System.out.println("    [JSON] Running JSON-specific schema validation + analysis...");
    }
}
