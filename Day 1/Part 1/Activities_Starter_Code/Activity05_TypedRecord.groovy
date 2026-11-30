// Activity05_TypedRecord.groovy
// Activity 5: Turn one text record into correctly typed variables.
import java.time.LocalDate

def line = 'A102,2026-11-02,2026-11-03, Brightside Co ,1,19.99'

// Step 1: Split the line and unpack the six fields with multiple assignment
// TODO: def (idText, orderText, dispatchText, customerText, qtyText, priceText) = line.split(',', -1)


// Step 2: Declare typed variables and convert each field
// TODO: String orderId        <- idText
// TODO: LocalDate orderDate   <- LocalDate.parse(orderText)
// TODO: String customer       <- customerText with spaces trimmed
// TODO: int quantity          <- qtyText.toInteger()
// TODO: BigDecimal unitPrice  <- priceText.toBigDecimal()


// Step 3: Print each value with its run-time class
// TODO: e.g. println "quantity = ${quantity} (${quantity.class.simpleName})"


// Step 4: Calculate the line total with an expression
// TODO: BigDecimal lineTotal = quantity * unitPrice, then print it


// Step 5: Mark the order id as final and confirm the record is ready
// TODO: final String KEY = orderId
// TODO: print "Record <KEY> converted: <customer> owes <lineTotal>"

