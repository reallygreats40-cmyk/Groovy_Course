// S22_LogicalAndTruth.groovy
// &&, ||, ! and "Groovy truth": how any value behaves in a condition.

def values = [null, '', ' ', 'North', 0, 0.0, 5, [], [1, 2]]
for (v in values) {
    def shown = v instanceof String ? "'${v}'" : "${v}"
    println "${shown.padRight(8)} -> ${v ? 'true' : 'false'}"
}

// && and || stop as soon as the answer is known ("short-circuit")
def quantity = null
if (quantity != null && quantity > 0) println 'positive'   // safe: right side skipped
else println 'quantity missing or not positive'

// ! negates; use it to read conditions naturally
def region = ''
if (!region) println 'region is blank'

// Pitfall: a quantity of 0 is false, so test numbers explicitly
def qty = 0
println qty ? 'has quantity' : 'no quantity (but 0 may be valid!)'
println qty != null ? 'has quantity' : 'no quantity'
