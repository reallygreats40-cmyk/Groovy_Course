// S16_Interpolation.groovy
// ${...} inserts the value of ANY expression into a double-quoted string.

def orderId = 1004
def product = 'Widget'
def quantity = 10
def unitPrice = 2.50

println "Order $orderId: $quantity x $product"                // $name shorthand
println "Line total: ${quantity * unitPrice}"                  // expression
println "Product code: ${product.take(3).toUpperCase()}-${orderId}"
println "Status: ${quantity >= 10 ? 'bulk' : 'standard'}"     // ternary inside

// Single quotes do NOT interpolate
println 'Single quotes: ${quantity}'

// Dollar signs for currency: escape them, or put the symbol in single quotes
println "Price: \$${unitPrice}"

// A GString becomes a String when you need one
String fileName = "report_${orderId}.csv"                     // converted on assignment
println "${fileName} (${fileName.class.simpleName})"
println "Equal? ${'Widget' == "${product}"}"                   // compares the text
