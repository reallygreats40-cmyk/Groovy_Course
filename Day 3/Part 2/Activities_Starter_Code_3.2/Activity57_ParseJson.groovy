// Activity57_ParseJson.groovy
// Activity 57: Read orders from JSON and summarise them, coping with missing and odd values.
import groovy.json.JsonSlurper

// Step 1: Parse data/orders.json with new JsonSlurper().parse(new File(...))
//         and print the export time and the number of orders
// TODO

// Step 2: Write int toQty(value): a quantity may be a number (10) or a string ("2"),
//         so convert with value.toString().toInteger()
// TODO

// Step 3: For each order print: id, status, customer name, email (or '(no email)'),
//         number of lines and total = sum of toQty(qty) x price  (use sum(0.00) { ... } so
//         an order with no lines gives 0.00)
// TODO

// Step 4: Print the ids of orders with no lines, with no customer email,
//         and with any quantity stored as a String (instanceof String)
// TODO

// Step 5: Print totals by status (groupBy + collectEntries), revenue excluding
//         cancelled orders, and units sold per sku (flatten the lines, then groupBy sku)
// TODO
