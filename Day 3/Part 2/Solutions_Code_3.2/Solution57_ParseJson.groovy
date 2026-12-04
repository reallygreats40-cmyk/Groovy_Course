// Solution57_ParseJson.groovy
// Activity 57: Read orders from JSON and summarise them, coping with missing and odd values.
import groovy.json.JsonSlurper

// Step 1: Parse the file into maps and lists
def doc = new JsonSlurper().parse(new File('data/orders.json'))
println "exported ${doc.exported}: ${doc.orders.size()} orders"

// Step 2: A helper that converts a quantity that may arrive as a number or a string
int toQty(value) { value.toString().toInteger() }

// Step 3: One line per order: id, status, customer, contact, lines and total
doc.orders.each { o ->
    def total = o.lines.sum(0.00) { toQty(it.qty) * it.price }
    def contact = o.customer.email ?: '(no email)'
    println "${o.id} ${o.status.padRight(9)} ${o.customer.name.padRight(17)} ${contact.padRight(27)} " +
            "lines=${o.lines.size()} total=${total}"
}

// Step 4: Problems worth reporting
println "no lines        : ${doc.orders.findAll { !it.lines }*.id}"
println "no email        : ${doc.orders.findAll { !it.customer.email }*.id.unique()}"
println "text quantities : ${doc.orders.findAll { o -> o.lines.any { it.qty instanceof String } }*.id}"

// Step 5: Totals by status, and revenue excluding cancelled orders
def totals = doc.orders.groupBy { it.status }.collectEntries { status, os ->
    [status, os.sum { o -> o.lines.sum(0.00) { toQty(it.qty) * it.price } }]
}
println "totals by status: ${totals}"
println "revenue (not cancelled): ${totals.findAll { it.key != 'cancelled' }.values().sum()}"
def allLines = doc.orders*.lines.flatten()
def units = allLines.groupBy { it.sku }.collectEntries { k, v -> [k, v.sum { toQty(it.qty) }] }
println "units by sku: ${units.sort()}"
