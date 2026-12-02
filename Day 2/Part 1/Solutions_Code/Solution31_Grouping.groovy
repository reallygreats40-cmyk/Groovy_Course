// Solution31_Grouping.groovy
// Activity 31: group and count the order lines (see S47).

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// Step 1: how many orders have each status?
println "By status: ${rows.countBy { it.status }}"

// Step 2: how many orders are in each category?
println "By category: ${rows.countBy { it.category }}"

// Step 3: the order ids in each region
def byRegion = rows.groupBy { it.region }
println "Ids by region: ${byRegion.collectEntries { region, list -> [region, list*.id] }}"

// Step 4: shipped revenue per region (usable rows only)
def shippedRevenue = rows
    .findAll { it.status == 'shipped' && it.qty.isInteger() && it.price.isBigDecimal() }
    .groupBy { it.region }
    .collectEntries { region, list ->
        [region, list.sum { it.qty.toInteger() * it.price.toBigDecimal() }]
    }
println "Shipped revenue: ${shippedRevenue}"

// Step 5: split into shipped and not shipped
def (shipped, other) = rows.split { it.status == 'shipped' }
println "Shipped ${shipped.size()}, other ${other.size()}: ${other*.id}"
