// Activity31_Grouping.groovy
// Activity 31: group and count the order lines (see S47).
// Complete each TODO, remove the // in front of the println lines, then run.

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// TODO 1: use countBy to count the rows for each status

// println "By status: ${ ... }"

// TODO 2: use countBy to count the rows for each category

// println "By category: ${ ... }"

// TODO 3: use groupBy to group the rows by region

// println "Ids by region: ${byRegion.collectEntries { region, list -> [region, list*.id] }}"

// TODO 4: complete the chain: group the usable shipped rows by region,
//         then add up qty * price for each region
def shippedRevenue = rows
    .findAll { it.status == 'shipped' && it.qty.isInteger() && it.price.isBigDecimal() }
    // .groupBy { ... }
    // .collectEntries { region, list ->
    //     [region, list.sum { it.qty.toInteger() * it.price.toBigDecimal() }]
    // }

// println "Shipped revenue: ${shippedRevenue}"

// TODO 5: use split to divide rows into shipped and other
//         Hint: def (shipped, other) = rows.split { ... }

// println "Shipped ${shipped.size()}, other ${other.size()}: ${other*.id}"
