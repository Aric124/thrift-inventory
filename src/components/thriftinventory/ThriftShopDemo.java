package components.thriftinventory;

import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.thriftinventory.ThriftInventory;
import components.thriftinventory.ThriftInventory1L;

/**
 * Use case 1: a {@code ThriftInventory} used on its own, as a reseller's
 * running inventory. Sources some thrifted pieces, sells a few, and prints a
 * business report using the component's enhanced methods.
 */
public final class ThriftShopDemo {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private ThriftShopDemo() {
    }

    /**
     * Formats an amount in cents as a dollar string.
     *
     * @param cents
     *            the amount, in cents
     * @return the amount formatted like "$12.05"
     * @ensures dollars = the amount written in dollars and cents
     */
    private static String dollars(int cents) {
        String result;
        if (cents < 0) {
            result = "-" + dollars(-cents);
        } else {
            int remainder = cents % 100;
            String pad = "";
            if (remainder < 10) {
                pad = "0";
            }
            result = "$" + cents / 100 + "." + pad + remainder;
        }
        return result;
    }

    /**
     * Runs the demo.
     *
     * @param args
     *            the command-line arguments; unused
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        ThriftInventory shop = new ThriftInventory1L();

        // Sourcing trip: name, cost paid, asking price (all in cents)
        shop.add("vintage denim jacket", 1500, 4500);
        shop.add("band tee", 400, 2800);
        shop.add("leather boots", 2000, 6000);
        shop.add("y2k mini skirt", 600, 2200);
        shop.add("cargo pants", 900, 3500);

        out.println("=== After the sourcing trip ===");
        out.println("Items listed: " + shop.size());
        out.println("Total spent: " + dollars(shop.totalCost()));
        out.println("Stock value (asking): " + dollars(shop.stockValue()));

        // Some listings sell
        shop.markSold("band tee");
        shop.markSold("vintage denim jacket");
        shop.markSold("cargo pants");

        out.println();
        out.println("=== After three sales ===");
        out.println("Items sold: " + shop.soldCount());
        out.println("Profit so far: " + dollars(shop.profit()));
        out.println("Best seller: " + shop.bestSeller());
        out.println("Remaining stock value: " + dollars(shop.stockValue()));

        out.println();
        out.println("=== Item by item ===");
        for (String name : shop) {
            String status = "unsold";
            if (shop.isSold(name)) {
                status = "SOLD";
            }
            out.println(
                    name + ": paid " + dollars(shop.cost(name)) + ", asking "
                            + dollars(shop.price(name)) + " (" + status + ")");
        }

        out.close();
    }
}