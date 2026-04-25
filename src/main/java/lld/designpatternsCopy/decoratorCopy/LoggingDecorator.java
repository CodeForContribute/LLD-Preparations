package lld.designpatternsCopy.decoratorCopy;

public class LoggingDecorator extends DataSourceDecorator{

    public LoggingDecorator(DataSource wrapped){
        super(wrapped);
    }

    @Override
    public void writeData(String data) {
        System.out.println("  [LOG] Writing " + data.length() + " chars at " + System.currentTimeMillis());
        super.writeData(data);
    }

    @Override
    public String readData() {
        System.out.println("  [LOG] Reading at " + System.currentTimeMillis());
        return super.readData();
    }
}
