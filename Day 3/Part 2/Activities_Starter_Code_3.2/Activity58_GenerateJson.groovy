// Activity58_GenerateJson.groovy
// Activity 58: Produce a customer summary as JSON with JsonBuilder and JsonGenerator.
import groovy.json.JsonBuilder
import groovy.json.JsonGenerator
import groovy.json.JsonSlurper
import java.time.LocalDate

// Given: orders that are not cancelled, and a total for one order
def orders = new JsonSlurper().parse(new File('data/orders.json')).orders
                              .findAll { it.status != 'cancelled' }
BigDecimal orderTotal(Map o) { o.lines.sum(0.00) { it.qty.toString().toInteger() * it.price } }

// Step 1: Group the orders by customer id and build one map per customer:
//         [id, name, email, orders (list of ids), total, pending (count, or null when 0)]
//         Sort with the largest total first.
// TODO

// Step 2: Use JsonBuilder to create { report, customerCount, revenue, top, detail }
//         and write builder.toPrettyString() to output/customers.json
//         (create the folder first with new File('output').mkdirs())
// TODO

// Step 3: Build a JsonGenerator with excludeNulls() and a LocalDate converter
//         (format dd/MM/yyyy); print a compact JSON with generated = 10 November 2026
//         and, for each customer, only id, email and pending (subMap)
// TODO

// Step 4: Read output/customers.json back with JsonSlurper; print the customer count,
//         revenue and top customer; assert that the detail ids match your list
// TODO
