// StockStore.groovy
// The stock "database": a CSV file, with one method for each CRUD operation.
import groovy.transform.TypeChecked
import java.math.RoundingMode

@TypeChecked
class StockStore {

    static final String HEADER = 'product_id,name,stock,unit_price'

    // ---------- Step 1: READ ----------
    // All product rows, without the header and without blank lines.
    static List<String> readProducts(File file) {
        List<String> rows = []
        for (String line in file.readLines().drop(1)) {
            if (!line.trim().isEmpty()) rows << line
        }
        return rows
    }

    // The row for one product id, or null if there is no such product.
    static String findProduct(File file, String id) {
        for (String line in readProducts(file)) {
            if (line.split(',', -1)[0] == id) return line
        }
        return null
    }

    // ---------- Step 2: VALIDATE ----------
    // Returns '' when the values are valid, otherwise the reason.
    static String checkProduct(String id, String name, String stockText, String priceText) {
        String stock = stockText.trim()
        String price = priceText.trim()
        if (id.trim().isEmpty())       return 'missing id'
        if (name.trim().isEmpty())     return 'missing name'
        if (!stock.isInteger())        return 'stock is not a whole number'
        if (stock.toInteger() < 0)     return 'negative stock'
        if (!price.isBigDecimal())     return 'price is not a number'
        if (price.toBigDecimal() <= 0) return 'price must be above zero'
        return ''
    }

    // Stock value = stock x unit price, rounded once to 2 decimal places.
    static BigDecimal stockValue(String stockText, String priceText) {
        int stock = stockText.trim().toInteger()
        BigDecimal price = priceText.trim().toBigDecimal()
        return (stock * price).setScale(2, RoundingMode.HALF_UP)
    }

    // Total value of all products in the file.
    static BigDecimal totalValue(File file) {
        BigDecimal total = 0
        for (String line in readProducts(file)) {
            String[] p = line.split(',', -1)
            total += stockValue(p[2], p[3])
        }
        return total
    }

    // ---------- Step 3: CREATE ----------
    // Adds a product. Returns '' on success, otherwise the reason.
    static String addProduct(File file, String id, String name,
                             String stockText, String priceText) {
        String reason = checkProduct(id, name, stockText, priceText)
        if (!reason.isEmpty()) return reason
        if (findProduct(file, id.trim()) != null) return id.trim() + ' already exists'
        file << id.trim() + ',' + name.trim() + ',' +
                stockText.trim() + ',' + priceText.trim() + '\n'
        return ''
    }

    // ---------- Step 4: UPDATE ----------
    // Changes the stock of one product. Returns '' on success, otherwise the reason.
    static String updateStock(File file, String id, String newStockText) {
        String stock = newStockText.trim()
        if (!stock.isInteger())    return 'stock is not a whole number'
        if (stock.toInteger() < 0) return 'negative stock'
        if (findProduct(file, id) == null) return id + ' not found'

        String newText = HEADER + '\n'
        for (String line in readProducts(file)) {
            String[] p = line.split(',', -1)
            if (p[0] == id) {
                newText += p[0] + ',' + p[1] + ',' + stock + ',' + p[3] + '\n'
            } else {
                newText += line + '\n'
            }
        }
        file.text = newText                       // write the whole file again
        return ''
    }

    // ---------- Step 5: DELETE ----------
    // Removes one product. Returns true if it was found and removed.
    static boolean deleteProduct(File file, String id) {
        if (findProduct(file, id) == null) return false
        String newText = HEADER + '\n'
        for (String line in readProducts(file)) {
            if (line.split(',', -1)[0] != id) newText += line + '\n'
        }
        file.text = newText
        return true
    }
}
