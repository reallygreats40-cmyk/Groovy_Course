// Activity50_Encapsulation.groovy
// Activity 50: A stock item that protects its data, with a factory method and annotations.
import groovy.transform.EqualsAndHashCode
import groovy.transform.ToString

// Step 1: Add @ToString(includeNames = true, includes = ['sku', 'name', 'quantity'])
//         and @EqualsAndHashCode(includes = 'sku') to the class
class StockItem {
    // TODO: final String sku; String name; private int quantity; BigDecimal unitCost
    // TODO: constructor (String sku, String name, int quantity, BigDecimal unitCost)
    //       that calls setQuantity(quantity) so validation also applies here

    // Step 2: int getQuantity() and void setQuantity(int value), which throws
    //         IllegalArgumentException for a negative value
    // TODO

    // Step 3: BigDecimal getStockValue() (quantity x unitCost) and void remove(int units)
    // TODO

    // Step 4: static StockItem fromCsv(String line) using fields 0, 1, 3 and 5
    // TODO
}

// Step 5: Load data/inventory.csv with StockItem.fromCsv, catching IllegalArgumentException;
//         print the count and total value; remove 20 then 500 units from the first item;
//         show that two items with the same sku are equal
// TODO

println 'Starter file: complete the TODO steps, then run again.'
