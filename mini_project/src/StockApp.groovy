// StockApp.groovy
// The stock control app: one day of stock changes using every CRUD method.
// Progress goes to the console (stdout); problems go to stderr (red in Eclipse).
final File start = new File('data/stock_start.csv')
final File data  = new File('data/stock.csv')

if (!start.exists()) {
    System.err.println "ERROR: ${start.path} not found"
    System.exit(1)                                   // 1 = the app could not run
}
data.text = start.text                               // each run starts from the same data

// Prints one line per product and the total value.
def printStock(File file) {
    for (String line in StockStore.readProducts(file)) {
        String[] p = line.split(',', -1)
        String value = StockStore.stockValue(p[2], p[3]).toString()
        println "  ${p[0]}  ${p[1].padRight(9)} stock ${p[2].padLeft(3)}   value ${value.padLeft(7)}"
    }
    println "  Total stock value: ${StockStore.totalValue(file)}"
}

// Reports one change: OK to stdout, or WARN to stderr. Returns true if it worked.
boolean report(String change, String reason) {
    if (reason.isEmpty()) { println "OK    ${change}"; return true }
    System.err.println "WARN  ${change}: ${reason}"
    return false
}

println 'STOCK AT START OF DAY'
printStock(data)

int problems = 0
String result

result = StockStore.addProduct(data, 'P006', 'Charger', '8', '24.99')    // CREATE
if (!report('Add P006 Charger', result)) problems++

result = StockStore.addProduct(data, 'P007', 'Hinge', '-3', '1.75')      // CREATE
if (!report('Add P007 Hinge', result)) problems++

result = StockStore.updateStock(data, 'P002', '10')                      // UPDATE
if (!report('Update P002 stock 10', result)) problems++

result = StockStore.updateStock(data, 'P009', '5')                       // UPDATE
if (!report('Update P009 stock 5', result)) problems++

result = StockStore.deleteProduct(data, 'P005') ? '' : 'P005 not found'  // DELETE
if (!report('Delete P005', result)) problems++

println 'STOCK AT END OF DAY'
printStock(data)
println "Changes rejected: ${problems}"
System.exit(problems == 0 ? 0 : 2)       // 2 = ran, but some changes were rejected
