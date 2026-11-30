// S09_Variables.groovy
// Four ways to declare a variable, plus multiple assignment.

def region = 'North'          // def: type decided at run time
String product = 'Widget'     // explicit type: checked on assignment
var quantity = 4              // var: same as def (Groovy 3+)
final VAT_RATE = 0.20         // final: cannot be reassigned

println "${region} | ${product} | ${quantity} | VAT ${VAT_RATE}"

// Multiple assignment: unpack fields of a record in one statement
def record = '1001,2026-11-02,North,Widget,4,2.50'.split(',')
def (orderId, date, reg) = record     // takes the first three values
println "Order ${orderId} on ${date} in ${reg}"

// An explicit type converts or rejects values on assignment
int units = 7.9               // a BigDecimal is narrowed to int
println "units = ${units}"
// VAT_RATE = 0.25            // would fail: cannot modify final variable
