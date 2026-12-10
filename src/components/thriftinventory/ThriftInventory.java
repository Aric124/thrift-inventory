package components.thriftinventory;

/**
 * Enhanced interface for ThriftInventory. Adds reporting methods that can be
 * built entirely from the kernel methods. Money is in cents.
 */
public interface ThriftInventory extends ThriftInventoryKernel {

    /**
     * Reports the number of items that have sold.
     *
     * @return the number of sold items in this
     * @ensures soldCount = |{a : a is in this where a.sold}|
     */
    int soldCount();

    /**
     * Reports the total amount paid for all items in this.
     *
     * @return the sum of the costs of all items, in cents
     * @ensures totalCost = sum of a.cost for all a in this
     */
    int totalCost();

    /**
     * Reports the total asking price of the items that have not sold.
     *
     * @return the sum of the prices of unsold items, in cents
     * @ensures stockValue = sum of a.price for all a in this where not a.sold
     */
    int stockValue();

    /**
     * Reports the profit made so far on sold items.
     *
     * @return the sum of (price - cost) over sold items, in cents
     * @ensures profit = sum of (a.price - a.cost) for all a in this where
     *          a.sold
     */
    int profit();

    /**
     * Reports the name of the sold item that made the most profit.
     *
     * @return the name of the most profitable sold item
     * @requires there is at least one sold item in this
     * @ensures bestSeller is the name of a sold item a in this such that for
     *          every sold item b in this, a.price - a.cost >= b.price - b.cost
     */
    String bestSeller();
}