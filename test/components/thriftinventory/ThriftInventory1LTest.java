package components.thriftinventory;

/**
 * Customized JUnit test fixture for {@code ThriftInventory1L}.
 */
public class ThriftInventory1LTest extends ThriftInventoryTest {

    @Override
    protected final ThriftInventory constructorTest() {
        return new ThriftInventory1L();
    }

    @Override
    protected final ThriftInventory constructorRef() {
        return new ThriftInventory1L();
    }
}