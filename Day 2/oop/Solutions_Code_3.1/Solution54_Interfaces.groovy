// Solution54_Interfaces.groovy
// Activity 54: Several report formats behind one interface.

// Step 1: The interface: one required method and one default method
interface StockReport {
    String render(List<Map> rows)
    default String title() { 'Stock report' }
}

// Step 2: Three classes that implement the interface in different ways
class PlainStockReport implements StockReport {
    String render(List<Map> rows) {
        rows.collect { "${it.sku}  ${it.name.padRight(16)} ${it.quantity.toString().padLeft(4)}" }.join('\n')
    }
}
class CsvStockReport implements StockReport {
    String title() { 'Stock report (CSV)' }
    String render(List<Map> rows) {
        (['sku,name,quantity'] + rows.collect { "${it.sku},${it.name},${it.quantity}" }).join('\n')
    }
}
class HtmlStockReport implements StockReport {
    String render(List<Map> rows) {
        def body = rows.collect { "  <tr><td>${it.sku}</td><td>${it.name}</td><td>${it.quantity}</td></tr>" }
        (['<table>'] + body + ['</table>']).join('\n')
    }
}

// Step 3: A method that depends only on the interface
void publish(StockReport report, List<Map> rows) {
    println "== ${report.title()}"
    println report.render(rows)
}

def rows = new File('data/inventory.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [sku: f[0], name: f[1], quantity: f[3].toInteger()]
}
def lowStock = rows.findAll { it.quantity < 20 }

// Step 4: The same call works with every implementation
for (report in [new PlainStockReport(), new CsvStockReport(), new HtmlStockReport()]) {
    publish(report, lowStock.take(3))
}

// Step 5: A closure as a quick implementation of the one-method interface
StockReport countOnly = { List<Map> r -> "${r.size()} low-stock items: ${r*.sku.join(', ')}".toString() }
publish(countOnly, lowStock)
println "is a StockReport? ${countOnly instanceof StockReport}"
