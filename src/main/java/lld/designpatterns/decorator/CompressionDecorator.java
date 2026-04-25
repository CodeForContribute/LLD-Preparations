package lld.designpatterns.decorator;

// Simulates compression by reporting original vs "compressed" length
public class CompressionDecorator extends DataSourceDecorator {

    public CompressionDecorator(DataSource wrapped) {
        super(wrapped);
    }

    @Override
    public void writeData(String data) {
        // Simulated compression (real code would use GZip/Deflate)
        System.out.println("  [COMPRESS] " + data.length() + " chars -> " + (data.length() * 6 / 10) + " chars");
        super.writeData(data);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("  [DECOMPRESS] Decompressed data");
        return data;
    }
}
