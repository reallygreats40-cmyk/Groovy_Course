// Solution32_SimplePipeline.groovy
// Activity 32: put the pieces together in short closure chains
// (see S49 and the From Loops to Closures slide).

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// Step 1: rewrite this loop as one line with count
int pending = 0
for (r in rows) if (r.status == 'pending') pending++
println "Pending (loop): ${pending}"
println "Pending (closure): ${rows.count { it.status == 'pending' }}"

// Step 2: the regions, without repeats, in A to Z order
def regions = rows
    .collect { it.region }
    .unique()
    .sort()
println "Regions: ${regions}"

// Step 3: shipped revenue per customer
def revenueByCustomer = rows
    .findAll { it.status == 'shipped' }                          // keep shipped
    .findAll { it.qty.isInteger() && it.price.isBigDecimal() }   // keep usable
    .collect { it + [total: it.qty.toInteger() * it.price.toBigDecimal()] }
    .groupBy { it.customer }                                     // one list per customer
    .collectEntries { name, list -> [name, list.sum { it.total }] }
println "Revenue by customer: ${revenueByCustomer}"

// Step 4: print the order ids in batches of 5
rows*.id.collate(5).each { println it }
