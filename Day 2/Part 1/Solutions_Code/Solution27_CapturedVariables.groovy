// Solution27_CapturedVariables.groovy
// Activity 27: closures that change outer variables, and a method
// that returns a closure (see S41).

// Step 1: a closure that updates a counter declared outside it
def blanks = 0
def checkQty = { String qty ->
    if (qty.trim().isEmpty()) { blanks++; return false }
    true
}
for (q in ['4', '', '10', ' ', '2']) println "'${q}' -> ${checkQty(q)}"
println "blank quantities: ${blanks}"

// Step 2: a method that returns a configured closure
Closure makeMinCheck(String field, BigDecimal min) {
    return { BigDecimal value ->
        value >= min ? null : "${field} ${value} is below ${min}"
    }
}
def qtyMin = makeMinCheck('quantity', 1)
println qtyMin(3)          // null = no problem
println qtyMin(0)
