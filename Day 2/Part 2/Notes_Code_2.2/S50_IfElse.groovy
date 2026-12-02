// S50_IfElse.groovy
// if / else if / else, guard clauses, and choosing the right condition style.

def classify(amount) {
    if (amount == null) {
        return 'missing'
    } else if (amount < 0) {
        return 'invalid (negative)'
    } else if (amount < 100) {
        return 'small'
    } else if (amount < 1000) {
        return 'medium'
    } else {
        return 'large'
    }
}
for (a in [null, -5, 42.50, 310.00, 1200.00]) println "${a} -> ${classify(a)}"

// Guard clauses: deal with bad cases first, then the main logic is not nested
def lines = new File('data/sales.csv').readLines().drop(1)
def total = 0.00
for (line in lines) {
    def f = line.split(',', -1)
    if (!f[4]) { println "skip ${f[0]}: no quantity"; continue }   // guard
    if (f[2] == 'West') continue                                     // guard
    total += f[4].toInteger() * f[5].toBigDecimal()                  // main logic
}
println "Total excluding West and blanks: ${total}"

// One-line choices: the ternary for two outcomes, Elvis for a default
def qty = 12
println qty >= 10 ? 'bulk' : 'standard'
def region = null
println region ?: 'Unknown region'
