// Solution29_Transforming.groovy
// Activity 29: transform the order lines with collect,
// collectEntries, sum and inject (see S45).

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// Provided: keep rows whose quantity and price are numbers,
// then convert those two fields from text to numbers.
def orders = rows
    .findAll { it.qty.isInteger() && it.price.isBigDecimal() }
    .collect { it + [qty: it.qty.toInteger(), price: it.price.toBigDecimal()] }
println "Usable rows: ${orders.size()} of ${rows.size()}"

// Step 1: one line total per order
def totals = orders.collect { it.qty * it.price }
println "Totals: ${totals}"

// Step 2: add a 'total' field to every order
def withTotal = orders.collect { it + [total: it.qty * it.price] }
println "First order: ${withTotal[0].id} total ${withTotal[0].total}"

// Step 3: a lookup map from order id to total
def totalById = withTotal.collectEntries { [(it.id): it.total] }
println "Total of O1005: ${totalById['O1005']}"

// Step 4: overall revenue, and total quantity with inject
println "Revenue: ${withTotal.sum { it.total }}"
println "Units: ${orders.inject(0) { acc, o -> acc + o.qty }}"
