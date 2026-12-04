// S93_JavaBeansAndDispatch.groovy
// Java classes as Groovy sees them: bean properties, checked exceptions, overloading.
// Needs lib/datatools.jar on the Build Path (see S92).
import datatools.StockRecord
import datatools.Describer
import java.text.ParseException

// 1. JavaBean getters and setters appear as Groovy properties
def r = new StockRecord('SKU-1', 12, 2.50)          // Java constructor
r.quantity = 20                                       // calls setQuantity(20)
println "${r.sku} qty=${r.quantity} active=${r.active} value=${r.value()}"   // isActive() -> active

// 2. The Groovy map constructor works with any Java class that has a no-argument constructor
def r2 = new StockRecord(sku: 'SKU-2', quantity: 5, unitPrice: 1.20)
println "map constructor: ${r2}"

// 3. Checked exceptions: Groovy does not force you to catch them, but you still can
def inputs = ['SKU-3;4;0.99', 'SKU-4;four;0.99', 'SKU-5;1']
inputs.each { text ->
    try {
        println "parsed  ${StockRecord.parse(text)}"
    } catch (ParseException e) {
        println "refused ${e.message}"
    }
}

// 4. Overloading: Groovy chooses the method by the RUN-TIME type of the argument
Object value = 'hello'
println "Groovy call : ${Describer.describe(value)}"           // String version
println "Java call   : ${Describer.describeFromJava(value)}"   // Object version (compile-time type)
println "Integer     : ${Describer.describe(42)}, list: ${Describer.describe([1, 2])}"
