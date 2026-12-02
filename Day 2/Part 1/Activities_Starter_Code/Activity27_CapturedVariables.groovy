// Activity27_CapturedVariables.groovy
// Activity 27: closures that change outer variables, and a method
// that returns a closure (see S41).
// Complete each TODO, remove the // in front of the println lines, then run.

def blanks = 0

// TODO 1: write a closure called checkQty with one parameter, String qty.
//         If qty.trim().isEmpty(), add 1 to blanks and return false.
//         Otherwise return true.

// for (q in ['4', '', '10', ' ', '2']) println "'${q}' -> ${checkQty(q)}"
// println "blank quantities: ${blanks}"

// TODO 2: complete this method so that it RETURNS a closure.
//         The closure takes BigDecimal value and returns null when
//         value >= min, otherwise "${field} ${value} is below ${min}"
Closure makeMinCheck(String field, BigDecimal min) {
    return null    // replace null with your closure: { BigDecimal value -> ... }
}

// def qtyMin = makeMinCheck('quantity', 1)
// println qtyMin(3)
// println qtyMin(0)
