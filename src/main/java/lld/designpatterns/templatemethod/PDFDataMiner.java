package lld.designpatterns.templatemethod;

public class PDFDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("    [PDF] Opening file with OCR engine: " + path);
    }

    @Override
    protected String extractData() {
        System.out.println("    [PDF] Running OCR to extract text blocks from pages...");
        return "Page 1: Revenue Report Q4\nPage 2: Charts and Graphs";
    }

    @Override
    protected Object parseData(String rawData) {
        String[] pages = rawData.split("\n");
        System.out.println("    [PDF] Parsed " + pages.length + " pages of content");
        return pages;
    }

    @Override
    protected void closeFile() {
        System.out.println("    [PDF] Releasing OCR engine and closing PDF");
    }

    @Override
    protected void sendReport() {
        System.out.println("    [PDF] Generating visual PDF report with charts...");
    }
}
