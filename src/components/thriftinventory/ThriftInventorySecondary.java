package components.thriftinventory;

/**
 * Layered implementations of secondary methods for {@code ThriftInventory}.
 *
 * <p>
 * Assuming a correct implementation of the kernel methods, all methods here are
 * implemented using only kernel methods.
 */
public abstract class ThriftInventorySecondary implements ThriftInventory {

    @Override
    public final int soldCount() {
        int count = 0;
        for (String name : this) {
            if (this.isSold(name)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public final int totalCost() {
        int total = 0;
        for (String name : this) {
            total += this.cost(name);
        }
        return total;
    }

    @Override
    public final int stockValue() {
        int total = 0;
        for (String name : this) {
            if (!this.isSold(name)) {
                total += this.price(name);
            }
        }
        return total;
    }

    @Override
    public final int profit() {
        int total = 0;
        for (String name : this) {
            if (this.isSold(name)) {
                total += this.price(name) - this.cost(name);
            }
        }
        return total;
    }

    @Override
    public final String bestSeller() {
        assert this.soldCount() > 0 : "Violation of: at least one item sold";

        String best = "";
        int bestMargin = Integer.MIN_VALUE;
        for (String name : this) {
            if (this.isSold(name)) {
                int margin = this.price(name) - this.cost(name);
                if (margin > bestMargin) {
                    bestMargin = margin;
                    best = name;
                }
            }
        }
        return best;
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder("{");
        boolean first = true;
        for (String name : this) {
            if (!first) {
                result.append(", ");
            }
            first = false;
            result.append("(").append(name).append(", ").append(this.cost(name))
                    .append(", ").append(this.price(name)).append(", ")
                    .append(this.isSold(name)).append(")");
        }
        result.append("}");
        return result.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        boolean result = false;
        if (obj == this) {
            result = true;
        } else if (obj instanceof ThriftInventory) {
            ThriftInventory other = (ThriftInventory) obj;
            result = this.size() == other.size();
            for (String name : this) {
                if (!other.contains(name) || other.cost(name) != this.cost(name)
                        || other.price(name) != this.price(name)
                        || other.isSold(name) != this.isSold(name)) {
                    result = false;
                }
            }
        }
        return result;
    }

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 0;
        for (String name : this) {
            int itemHash = name.hashCode();
            itemHash = prime * itemHash + this.cost(name);
            itemHash = prime * itemHash + this.price(name);
            itemHash = prime * itemHash + Boolean.hashCode(this.isSold(name));
            result += itemHash;
        }
        return result;
    }
}