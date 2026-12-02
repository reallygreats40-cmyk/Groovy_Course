// Activity30_Sorting.groovy
// Activity 30: sort the orders with closures (see S46).
// Complete each TODO, remove the // in front of the println lines, then run.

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

// TODO 1: sort(false) by total, smallest first, and print the ids

// println "Ascending: ${orders.sort(false) { ... }*.id}"

// TODO 2: sort by total, largest first (hint: negate the total)

// println "Descending: ${ ... }"

// TODO 3: the three largest orders (hint: sort, then take(3))

// println "Top 3: ${ ... }"

// TODO 4: the largest and smallest order, with max { } and min { }

// println "Max: ${ ... }  Min: ${ ... }"

// TODO 5: complete the comparator: region A to Z, then total largest first
//         Hint: a.region <=> b.region ?: b.total <=> a.total
def byRegionThenTotal = { a, b -> 0 }    // replace 0 with the comparison

// println "By region, then total: ${orders.sort(false, byRegionThenTotal)*.id}"

// Step 6 (no change needed): sort(false) leaves the original order unchanged
println "Original: ${orders*.id}"
