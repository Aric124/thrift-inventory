package components.thriftinventory;

import components.standard.Standard;

/**
 * Kernel interface for ThriftInventory. Money is in cents.
 *
 * @mathmodel type ThriftInventoryKernel is modeled by set of (name: string of
 *            character, cost: integer, price: integer, sold: boolean)
 * @initially <pre>
 * ensures this = {}
 * </pre>
 */
public interface ThriftInventoryKernel
        extends Standard<ThriftInventory>, Iterable<String> {

    /**
     * Adds a new, unsold item to this.
     *
     * @param name
     *            the unique name of the item
     * @param cost
     *            the amount paid, in cents
     * @param price
     *            the asking price, in cents
     * @updates this
     * @requires name is not the name of an item in this and cost >= 0 and price
     *           >= 0
     * @ensures this = #this union {(name, cost, price, false)}
     */
    void add(String name, int cost, int price);

    /**
     * Removes the item called {@code name} from this.
     *
     * @param name
     *            the name of the item to remove
     * @updates this
     * @requires name is in {a.name : a is in this}
     * @ensures this = #this \ {a : a is in #this where a.name = name}
     */
    void remove(String name);

    /**
     * Reports whether an item called {@code name} is in this.
     *
     * @param name
     *            the name to look for
     * @return true iff an item called {@code name} is in this
     * @ensures contains = (name is in {a.name : a is in this})
     */
    boolean contains(String name);

    /**
     * Reports the cost paid for the item called {@code name}.
     *
     * @param name
     *            the name of the item
     * @return the cost of the item, in cents
     * @requires name is in {a.name : a is in this}
     * @ensures cost = the cost of the item in this called name
     */
    int cost(String name);

    /**
     * Reports the asking price of the item called {@code name}.
     *
     * @param name
     *            the name of the item
     * @return the asking price of the item, in cents
     * @requires name is in {a.name : a is in this}
     * @ensures price = the price of the item in this called name
     */
    int price(String name);

    /**
     * Reports whether the item called {@code name} has sold.
     *
     * @param name
     *            the name of the item
     * @return true iff the item has sold
     * @requires name is in {a.name : a is in this}
     * @ensures isSold = the sold flag of the item in this called name
     */
    boolean isSold(String name);

    /**
     * Marks the item called {@code name} as sold.
     *
     * @param name
     *            the name of the item that sold
     * @updates this
     * @requires name is in {a.name : a is in this} and that item is not sold
     * @ensures this = #this with the item called name now marked sold
     */
    void markSold(String name);

    /**
     * Reports the number of items in this, sold or not.
     *
     * @return the number of items in this
     * @ensures size = |this|
     */
    int size();
}