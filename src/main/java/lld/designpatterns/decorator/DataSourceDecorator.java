package lld.designpatterns.decorator;

/*
 * Base decorator: wraps a DataSource and delegates to it.
 * Concrete decorators extend this and add behavior BEFORE or AFTER delegation.
 *
 * KEY INSIGHT: The decorator implements the SAME interface as the wrapped object.
 * This means decorators can wrap decorators → composable layers!
 */
public abstract class DataSourceDecorator implements DataSource {
    protected final DataSource wrapped;

    protected DataSourceDecorator(DataSource wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void writeData(String data) { wrapped.writeData(data); }

    @Override
    public String readData() { return wrapped.readData(); }
}
