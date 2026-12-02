// Activity29_Transforming.groovy
// Activity 29: transform the order lines with collect,
// collectEntries, sum and inject (see S45).
// Complete each TODO, remove the // in front of the println lines, then run.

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

// TODO 1: use collect to make a list of line totals (qty * price)

// println "Totals: ${totals}"

// TODO 2: use collect to add a 'total' field to every order
//         Hint: it + [total: it.qty * it.price]

// println "First order: ${withTotal[0].id} total ${withTotal[0].total}"

// TODO 3: use collectEntries on withTotal to build a map from id to total
//         Hint: [(it.id): it.total]

// println "Total of O1005: ${totalById['O1005']}"

// TODO 4: print the overall revenue with sum { it.total },
//         and the total quantity with inject(0) { acc, o -> acc + o.qty }

// println "Revenue: ${ ... }"
// println "Units: ${ ... }"
