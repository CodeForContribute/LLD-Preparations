package lld.designpatterns.templatemethod;

public class CSVDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("    [CSV] Opening file: " + path);
    }

    @Override
    protected String extractData() {
        System.out.println("    [CSV] Extracting rows from CSV...");
        return "name,age,city\nAlice,30,NYC\nBob,25,LA";
    }

    @Override
    protected Object parseData(String rawData) {
        String[] rows = rawData.split("\n");
        System.out.println("    [CSV] Parsed " + (rows.length - 1) + " data rows (excluding header)");
        return rows;
    }

    @Override
    protected void closeFile() {
        System.out.println("    [CSV] Closing CSV file reader");
    }
}
