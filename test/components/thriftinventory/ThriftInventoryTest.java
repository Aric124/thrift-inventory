package components.thriftinventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

import components.thriftinventory.ThriftInventory;

/**
 * JUnit test fixture for {@code ThriftInventory}'s constructor and kernel
 * methods.
 */
public abstract class ThriftInventoryTest {

    /**
     * Invokes the appropriate {@code ThriftInventory} constructor for the
     * implementation under test.
     *
     * @return the new inventory
     */
    protected abstract ThriftInventory constructorTest();

    /**
     * Invokes the appropriate {@code ThriftInventory} constructor for the
     * reference implementation.
     *
     * @return the new inventory
     */
    protected abstract ThriftInventory constructorRef();

    /**
     * Fills {@code inv} from items written as "name,cost,price,sold".
     *
     * @param inv
     *            the inventory to fill
     * @param items
     *            the items to add, each written as "name,cost,price,sold"
     * @return {@code inv}, now holding the items
     */
    private ThriftInventory createFromArgs(ThriftInventory inv,
            String... items) {
        for (String item : items) {
            String[] parts = item.split(",");
            inv.add(parts[0], Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]));
            if (Boolean.parseBoolean(parts[3])) {
                inv.markSold(parts[0]);
            }
        }
        return inv;
    }

    /**
     * Creates an inventory of the implementation under test.
     *
     * @param items
     *            the items to add, each written as "name,cost,price,sold"
     * @return the new inventory
     */
    private ThriftInventory createFromArgsTest(String... items) {
        return this.createFromArgs(this.constructorTest(), items);
    }

    /**
     * Creates an inventory of the reference implementation.
     *
     * @param items
     *            the items to add, each written as "name,cost,price,sold"
     * @return the new inventory
     */
    private ThriftInventory createFromArgsRef(String... items) {
        return this.createFromArgs(this.constructorRef(), items);
    }

    /*
     * Constructor
     */

    @Test
    public final void testConstructor() {
        ThriftInventory inv = this.constructorTest();
        ThriftInventory invExpected = this.constructorRef();
        assertEquals(invExpected, inv);
    }

    /*
     * add
     */

    @Test
    public final void testAddToEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        ThriftInventory invExpected = this
                .createFromArgsRef("jacket,1500,4000,false");
        inv.add("jacket", 1500, 4000);
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testAddToNonEmpty() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        ThriftInventory invExpected = this.createFromArgsRef(
                "jacket,1500,4000,false", "jeans,800,2500,false");
        inv.add("jeans", 800, 2500);
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testAddZeroCost() {
        ThriftInventory inv = this.createFromArgsTest();
        ThriftInventory invExpected = this
                .createFromArgsRef("freebie,0,1200,false");
        inv.add("freebie", 0, 1200);
        assertEquals(invExpected, inv);
    }

    /*
     * remove
     */

    @Test
    public final void testRemoveOnlyItem() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        ThriftInventory invExpected = this.createFromArgsRef();
        inv.remove("jacket");
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testRemoveOneOfSeveral() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true", "boots,2000,6000,false");
        ThriftInventory invExpected = this.createFromArgsRef(
                "jacket,1500,4000,false", "boots,2000,6000,false");
        inv.remove("jeans");
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testRemoveSoldThenReAdd() {
        ThriftInventory inv = this.createFromArgsTest("jeans,800,2500,true");
        ThriftInventory invExpected = this
                .createFromArgsRef("jeans,800,2500,false");
        inv.remove("jeans");
        inv.add("jeans", 800, 2500);
        assertEquals(invExpected, inv);
    }

    /*
     * contains
     */

    @Test
    public final void testContainsOnEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        assertFalse(inv.contains("jacket"));
    }

    @Test
    public final void testContainsPresent() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,false");
        assertTrue(inv.contains("jeans"));
    }

    @Test
    public final void testContainsAbsent() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        assertFalse(inv.contains("jeans"));
    }

    @Test
    public final void testContainsSoldItem() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,true");
        assertTrue(inv.contains("jacket"));
    }

    /*
     * cost and price
     */

    @Test
    public final void testCostSingle() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        assertEquals(1500, inv.cost("jacket"));
    }

    @Test
    public final void testCostPicksRightItem() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true");
        assertEquals(800, inv.cost("jeans"));
    }

    @Test
    public final void testCostZero() {
        ThriftInventory inv = this.createFromArgsTest("freebie,0,1200,false");
        assertEquals(0, inv.cost("freebie"));
    }

    @Test
    public final void testPriceSingle() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        assertEquals(4000, inv.price("jacket"));
    }

    @Test
    public final void testPricePicksRightItem() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true");
        assertEquals(2500, inv.price("jeans"));
    }

    /*
     * isSold and markSold
     */

    @Test
    public final void testIsSoldFalse() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        assertFalse(inv.isSold("jacket"));
    }

    @Test
    public final void testIsSoldTrue() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,true");
        assertTrue(inv.isSold("jacket"));
    }

    @Test
    public final void testIsSoldOnlyOneOfSeveral() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true");
        assertFalse(inv.isSold("jacket"));
        assertTrue(inv.isSold("jeans"));
    }

    @Test
    public final void testMarkSoldSingle() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        ThriftInventory invExpected = this
                .createFromArgsRef("jacket,1500,4000,true");
        inv.markSold("jacket");
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testMarkSoldLeavesOthersAlone() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,false");
        ThriftInventory invExpected = this.createFromArgsRef(
                "jacket,1500,4000,false", "jeans,800,2500,true");
        inv.markSold("jeans");
        assertEquals(invExpected, inv);
    }

    /*
     * size
     */

    @Test
    public final void testSizeEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        assertEquals(0, inv.size());
    }

    @Test
    public final void testSizeOne() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        assertEquals(1, inv.size());
    }

    @Test
    public final void testSizeCountsSoldAndUnsold() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true", "boots,2000,6000,false");
        assertEquals(3, inv.size());
    }

    /*
     * iterator
     */

    @Test
    public final void testIteratorVisitsEveryName() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true", "boots,2000,6000,false");
        Set<String> seen = new HashSet<>();
        int count = 0;
        for (String name : inv) {
            seen.add(name);
            count++;
        }
        Set<String> expected = new HashSet<>();
        expected.add("jacket");
        expected.add("jeans");
        expected.add("boots");
        assertEquals(3, count);
        assertEquals(expected, seen);
    }

    @Test
    public final void testIteratorOnEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        assertFalse(inv.iterator().hasNext());
    }

    /*
     * Standard methods: clear, newInstance, transferFrom
     */

    @Test
    public final void testClearNonEmpty() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false",
                "jeans,800,2500,true");
        ThriftInventory invExpected = this.createFromArgsRef();
        inv.clear();
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testClearEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        ThriftInventory invExpected = this.createFromArgsRef();
        inv.clear();
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testNewInstance() {
        ThriftInventory inv = this.createFromArgsTest("jacket,1500,4000,false");
        ThriftInventory invExpected = this
                .createFromArgsRef("jacket,1500,4000,false");
        ThriftInventory fresh = inv.newInstance();
        assertEquals(this.createFromArgsRef(), fresh);
        assertNotSame(inv, fresh);
        assertEquals(invExpected, inv);
    }

    @Test
    public final void testTransferFromNonEmptyToEmpty() {
        ThriftInventory inv = this.createFromArgsTest();
        ThriftInventory source = this.createFromArgsTest(
                "jacket,1500,4000,false", "jeans,800,2500,true");
        ThriftInventory invExpected = this.createFromArgsRef(
                "jacket,1500,4000,false", "jeans,800,2500,true");
        ThriftInventory sourceExpected = this.createFromArgsRef();
        inv.transferFrom(source);
        assertEquals(invExpected, inv);
        assertEquals(sourceExpected, source);
    }

    @Test
    public final void testTransferFromOverwritesTarget() {
        ThriftInventory inv = this.createFromArgsTest("boots,2000,6000,false");
        ThriftInventory source = this
                .createFromArgsTest("jacket,1500,4000,true");
        ThriftInventory invExpected = this
                .createFromArgsRef("jacket,1500,4000,true");
        ThriftInventory sourceExpected = this.createFromArgsRef();
        inv.transferFrom(source);
        assertEquals(invExpected, inv);
        assertEquals(sourceExpected, source);
    }

    @Test
    public final void testTransferFromEmptyToNonEmpty() {
        ThriftInventory inv = this.createFromArgsTest("boots,2000,6000,false");
        ThriftInventory source = this.createFromArgsTest();
        ThriftInventory invExpected = this.createFromArgsRef();
        inv.transferFrom(source);
        assertEquals(invExpected, inv);
        assertEquals(invExpected, source);
    }
}
