// Activity28_Filtering.groovy
// Activity 28: filter the order lines with closures (see S44).
// Complete each TODO, remove the // in front of the println lines, then run.

// Provided: read the CSV into a list of maps, one map per order line.
// split(',', -1) keeps an empty field, such as a blank quantity.
def rows = new File('data/order_lines.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [id: f[0], date: f[1], region: f[2], customer: f[3], product: f[4],
     category: f[5], qty: f[6], price: f[7], status: f[8]]
}

// TODO 1: use findAll to keep every row whose status is 'shipped'
def shipped = []    // replace [] with your findAll

println "Shipped: ${shipped.size()} ${shipped*.id}"

// TODO 2: use find to get the first row whose status is 'cancelled'

// println "First cancelled: ${rows.find { ... }.id}"

// TODO 3: use any to check whether any row has status 'lost'

// println "Any lost? ${ ... }"

// TODO 4: use every to check that every row has a region
//         Hint: an empty string counts as false, so { it.region } works

// println "All have a region? ${ ... }"

// TODO 5: use count to find how many rows are in the 'North' region

// println "North orders: ${ ... }"

// TODO 6: use grep(~/\d+/) on rows*.qty to keep only whole-number quantities

// println "Numeric quantities: ${ ... }"

// TODO 7: findAll rows where category is 'Software' AND status is 'shipped'
//         Hint: join the two tests with &&

// println "Software shipped: ${softwareShipped*.id}"
