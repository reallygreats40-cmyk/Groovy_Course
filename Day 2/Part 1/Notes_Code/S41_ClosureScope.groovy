// S41_ClosureScope.groovy
// Closures can READ and CHANGE variables from the surrounding code.
// This is what makes them "closures": they close over their context.

def rejected = 0
def check = { String qty ->
    if (!qty.isInteger()) { rejected++; return false }   // updates outer variable
    true
}
for (q in ['4', '', 'ten', '7']) println "${q.padRight(4)} -> ${check(q)}"
println "rejected so far: ${rejected}"

// A method that RETURNS a closure: a factory of configured validators
Closure makeLimitCheck(String field, BigDecimal limit) {
    return { BigDecimal value ->
        value <= limit ? null : "${field} ${value} exceeds ${limit}"
    }
}
def priceCheck = makeLimitCheck('unit_price', 50.00)
def qtyCheck   = makeLimitCheck('quantity', 8)
println priceCheck(19.99)        // null = no problem
println priceCheck(75.00)
println qtyCheck(10)

// Variables declared INSIDE the loop are new on every pass, so each closure
// keeps its own. The for-in variable itself is shared: copy it first.
def counters = []
for (name in ['north', 'south']) {
    def region = name                  // without this copy, both would say 'south'
    def count = 0
    counters << { -> "${region}: ${++count}" }
}
println "${counters[0]()} ${counters[0]()} ${counters[1]()}"
