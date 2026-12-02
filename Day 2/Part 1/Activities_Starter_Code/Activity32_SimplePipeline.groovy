// Activity32_SimplePipeline.groovy
// Activity 32: put the pieces together in short closure chains
// (see S49 and the From Loops to Closures slide).
// Complete each TODO, remove the // in front of the println lines, then run.

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// TODO 1: this loop counts the pending orders. Under it, do the same
//         in one line with count { }
int pending = 0
for (r in rows) if (r.status == 'pending') pending++
println "Pending (loop): ${pending}"

// println "Pending (closure): ${ ... }"

// TODO 2: build a list of the regions, without repeats, in A to Z order.
//         Write one step per line: .collect { it.region }, .unique(), .sort()

// println "Regions: ${regions}"

// TODO 3: shipped revenue per customer. Add the missing steps,
//         one per line, in this order:
//         a) .findAll { it.status == 'shipped' }
//         b) .findAll { it.qty.isInteger() && it.price.isBigDecimal() }
//         c) .collect { it + [total: it.qty.toInteger() * it.price.toBigDecimal()] }
//         d) .groupBy { it.customer }
//         e) .collectEntries { name, list -> [name, list.sum { it.total }] }
def revenueByCustomer = rows
    // add steps a) to e) here

// println "Revenue by customer: ${revenueByCustomer}"

// TODO 4: print the order ids in batches of 5
//         Hint: rows*.id.collate(5).each { println it }
