// Solution28_Filtering.groovy
// Activity 28: filter the order lines with closures (see S44).

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// Step 1: every shipped order
def shipped = rows.findAll { it.status == 'shipped' }
println "Shipped: ${shipped.size()} ${shipped*.id}"

// Step 2: the first cancelled order
println "First cancelled: ${rows.find { it.status == 'cancelled' }.id}"

// Step 3: is any order lost?
println "Any lost? ${rows.any { it.status == 'lost' }}"

// Step 4: does every order have a region?
println "All have a region? ${rows.every { it.region }}"

// Step 5: how many orders are from the North region?
println "North orders: ${rows.count { it.region == 'North' }}"

// Step 6: keep only the quantities that are whole numbers
println "Numeric quantities: ${rows*.qty.grep(~/\d+/)}"

// Step 7: two conditions in one closure
def softwareShipped = rows.findAll { it.category == 'Software' && it.status == 'shipped' }
println "Software shipped: ${softwareShipped*.id}"
