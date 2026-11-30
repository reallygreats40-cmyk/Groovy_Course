// S08_StatementsExpressions.groovy
// A STATEMENT performs an action; an EXPRESSION produces a value.

def quantity = 4                       // statement; no semicolon needed
def unitPrice = 2.50; def region = 'North'   // ';' only to share a line

def lineTotal = quantity * unitPrice   // 'quantity * unitPrice' is an expression
println "Line total: ${lineTotal}"     // ${...} embeds an expression in a string

// An assignment is itself an expression, so it has a value
def a, b
a = b = 0
println "a=${a}, b=${b}"

// if/else is a statement; the ternary operator is an expression
def band
if (lineTotal >= 10) { band = 'large' } else { band = 'small' }
def band2 = lineTotal >= 10 ? 'large' : 'small'
println "Band: ${band} / ${band2}"

// A long expression may continue on the next line after an operator
def grandTotal = 4 * 2.50 +
                 1 * 19.99
println "Grand total: ${grandTotal}"
