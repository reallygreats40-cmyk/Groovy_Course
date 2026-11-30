// Solution05_TypedRecord.groovy
// Activity 5: Turn one text record into correctly typed variables.
import java.time.LocalDate

def line = 'A102,2026-11-02,2026-11-03, Brightside Co ,1,19.99'

// Step 1: Split the line and unpack the six fields with multiple assignment
def (idText, orderText, dispatchText, customerText, qtyText, priceText) = line.split(',', -1)

// Step 2: Declare typed variables and convert each field
String     orderId   = idText
LocalDate  orderDate = LocalDate.parse(orderText)
String     customer  = customerText.trim()          // remove stray spaces
int        quantity  = qtyText.toInteger()
BigDecimal unitPrice = priceText.toBigDecimal()

// Step 3: Print each value with its run-time class
println "orderId   = ${orderId} (${orderId.class.simpleName})"
println "orderDate = ${orderDate} (${orderDate.class.simpleName})"
println "customer  = '${customer}' (${customer.class.simpleName})"
println "quantity  = ${quantity} (${quantity.class.simpleName})"
println "unitPrice = ${unitPrice} (${unitPrice.class.simpleName})"

// Step 4: Calculate the line total with an expression
BigDecimal lineTotal = quantity * unitPrice
println "lineTotal = ${lineTotal}"

// Step 5: Mark the order id as final and confirm the record is ready
final String KEY = orderId
println "Record ${KEY} converted: ${customer} owes ${lineTotal}"
