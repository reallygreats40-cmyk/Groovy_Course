// Solution30_Sorting.groovy
// Activity 30: sort the orders with closures (see S46).

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// Provided: keep usable rows and add a total to each
def orders = rows
    .findAll { it.qty.isInteger() && it.price.isBigDecimal() }
    .collect { it + [total: it.qty.toInteger() * it.price.toBigDecimal()] }

// Step 1: total, smallest first
println "Ascending: ${orders.sort(false) { it.total }*.id}"

// Step 2: total, largest first
println "Descending: ${orders.sort(false) { -it.total }*.id}"

// Step 3: the three largest orders
println "Top 3: ${orders.sort(false) { -it.total }.take(3)*.id}"

// Step 4: largest and smallest single order
println "Max: ${orders.max { it.total }.id}  Min: ${orders.min { it.total }.id}"

// Step 5: region A to Z, then total largest first
def byRegionThenTotal = { a, b -> a.region <=> b.region ?: b.total <=> a.total }
println "By region, then total: ${orders.sort(false, byRegionThenTotal)*.id}"

// Step 6: sort(false) left the original order unchanged
println "Original: ${orders*.id}"
