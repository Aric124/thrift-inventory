package components.thriftinventory;

import java.util.Iterator;

import components.map.Map;
import components.map.Map1L;
import components.set.Set;
import components.set.Set1L;

/**
 * {@code ThriftInventory} represented with two {@code Map}s and a {@code Set}.
 *
 * @convention <pre>
 * $this.costs.keys = $this.prices.keys  and
 * $this.soldNames is a subset of $this.costs.keys  and
 * for all n: string of character where (n is in $this.costs.keys)
 *   ($this.costs.value(n) >= 0  and  $this.prices.value(n) >= 0)
 * </pre>
 * @correspondence <pre>
 * this = {(n, $this.costs.value(n), $this.prices.value(n),
 *          n is in $this.soldNames) :
 *          n is in $this.costs.keys}
 * </pre>
 */
public class ThriftInventory1L extends ThriftInventorySecondary {

    /**
     * Cost of each item, in cents, keyed by item name.
     */
    private Map<String, Integer> costs;

    /**
     * Asking price of each item, in cents, keyed by item name.
     */
    private Map<String, Integer> prices;

    /**
     * Names of the items that have sold.
     */
    private Set<String> soldNames;

    /**
     * Creates a new, empty representation.
     */
    private void createNewRep() {
        this.costs = new Map1L<>();
        this.prices = new Map1L<>();
        this.soldNames = new Set1L<>();
    }

    /**
     * No-argument constructor.
     */
    public ThriftInventory1L() {
        this.createNewRep();
    }

    /*
     * Kernel methods
     */

    @Override
    public final void add(String name, int cost, int price) {
        assert name != null : "Violation of: name is not null";
        assert !this.contains(name) : "Violation of: name is not in this";
        assert cost >= 0 : "Violation of: cost >= 0";
        assert price >= 0 : "Violation of: price >= 0";

        this.costs.add(name, cost);
        this.prices.add(name, price);
    }

    @Override
    public final void remove(String name) {
        assert name != null : "Violation of: name is not null";
        assert this.contains(name) : "Violation of: name is in this";

        this.costs.remove(name);
        this.prices.remove(name);
        if (this.soldNames.contains(name)) {
            this.soldNames.remove(name);
        }
    }

    @Override
    public final boolean contains(String name) {
        assert name != null : "Violation of: name is not null";

        return this.costs.hasKey(name);
    }

    @Override
    public final int cost(String name) {
        assert name != null : "Violation of: name is not null";
        assert this.contains(name) : "Violation of: name is in this";

        return this.costs.value(name);
    }

    @Override
    public final int price(String name) {
        assert name != null : "Violation of: name is not null";
        assert this.contains(name) : "Violation of: name is in this";

        return this.prices.value(name);
    }

    @Override
    public final boolean isSold(String name) {
        assert name != null : "Violation of: name is not null";
        assert this.contains(name) : "Violation of: name is in this";

        return this.soldNames.contains(name);
    }

    @Override
    public final void markSold(String name) {
        assert name != null : "Violation of: name is not null";
        assert this.contains(name) : "Violation of: name is in this";
        assert !this.isSold(name) : "Violation of: item is not already sold";

        this.soldNames.add(name);
    }

    @Override
    public final int size() {
        return this.costs.size();
    }

    @Override
    public final Iterator<String> iterator() {
        return new ThriftInventory1LIterator();
    }

    /**
     * Iterator over the item names, built on the iterator of {@code costs}.
     */
    private final class ThriftInventory1LIterator implements Iterator<String> {

        /**
         * Iterator over the name/cost pairs of the outer {@code costs}.
         */
        private final Iterator<Map.Pair<String, Integer>> pairs;

        /**
         * No-argument constructor.
         */
        private ThriftInventory1LIterator() {
            this.pairs = ThriftInventory1L.this.costs.iterator();
        }

        @Override
        public boolean hasNext() {
            return this.pairs.hasNext();
        }

        @Override
        public String next() {
            assert this.hasNext() : "Violation of: ~this.unseen /= <>";

            return this.pairs.next().key();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException(
                    "remove operation not supported");
        }
    }

    /*
     * Standard methods
     */

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final ThriftInventory newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void transferFrom(ThriftInventory source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof ThriftInventory1L : ""
                + "Violation of: source is of dynamic type ThriftInventory1L";

        ThriftInventory1L localSource = (ThriftInventory1L) source;
        this.costs = localSource.costs;
        this.prices = localSource.prices;
        this.soldNames = localSource.soldNames;
        localSource.createNewRep();
    }
}