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
        // TODO 1: loop over readProducts(file); return the line whose
        //         first field, line.split(',', -1)[0], equals id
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
        // TODO 2: return 'negative stock' if the stock is below zero
        // TODO 3: return 'price is not a number' if the price is not a number
        // TODO 4: return 'price must be above zero' if the price is zero or less
        return ''
    }

    // Stock value = stock x unit price, rounded once to 2 decimal places.
    static BigDecimal stockValue(String stockText, String priceText) {
        // TODO 5: convert both values, multiply, then round once with
        //         setScale(2, RoundingMode.HALF_UP)
        return 0.00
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
        // TODO 6: if findProduct finds id.trim(), return id.trim() + ' already exists'
        // TODO 7: append the new row with <<, trimming each value; end it with '\n'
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
                // TODO 8: add this product's row to newText with the new stock value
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
            // TODO 9: add the line to newText only if its id is NOT the one to delete
        }
        file.text = newText
        return true
    }
}
