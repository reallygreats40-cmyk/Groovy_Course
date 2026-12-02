// Solution50_Encapsulation.groovy
// Activity 50: A stock item that protects its data, with a factory method and annotations.
import groovy.transform.EqualsAndHashCode
import groovy.transform.ToString

// Step 1: Annotations generate toString, equals and hashCode (equality by sku only)
@ToString(includeNames = true, includes = ['sku', 'name', 'quantity'])
@EqualsAndHashCode(includes = 'sku')
class StockItem {
    final String sku                       // cannot change after construction
    String name
    private int quantity
    BigDecimal unitCost

    StockItem(String sku, String name, int quantity, BigDecimal unitCost) {
        this.sku = sku
        this.name = name
        setQuantity(quantity)              // reuse the validation below
        this.unitCost = unitCost
    }

    // Step 2: A validating setter: negative stock is refused
    int getQuantity() { quantity }
    void setQuantity(int value) {
        if (value < 0) throw new IllegalArgumentException("${sku}: quantity cannot be negative (${value})")
        quantity = value
    }

    // Step 3: A derived property and a behaviour method
    BigDecimal getStockValue() { quantity * unitCost }
    void remove(int units) { setQuantity(quantity - units) }

    // Step 4: A static factory method that builds an item from a CSV line
    static StockItem fromCsv(String line) {
        def f = line.split(',', -1)
        new StockItem(f[0], f[1], f[3].toInteger(), f[5].toBigDecimal())
    }
}

// Step 5: Load items, catching the ones the class refuses
def items = []
for (line in new File('data/inventory.csv').readLines().drop(1)) {
    try {
        items << StockItem.fromCsv(line)
    } catch (IllegalArgumentException e) {
        println "refused: ${e.message}"
    }
}
println "loaded ${items.size()} items, total value ${items.sum { it.stockValue }}"
println items[0]

def oil = items[0]
oil.remove(20)
println "after removing 20: ${oil.quantity}"
try { oil.remove(500) } catch (IllegalArgumentException e) { println "refused: ${e.message}" }
println "same sku means equal: ${oil == new StockItem('SKU-001', 'Other name', 1, 1.00)}"
