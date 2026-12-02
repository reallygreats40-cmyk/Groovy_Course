// S64_ErrorStrategies.groovy
// Three ways a pipeline can react to bad records.

def rows = ['4,2.50', 'x,19.99', '10,2.50', '3,abc', '5,7.25']
def lineTotal = { String row ->
    def (q, p) = row.split(',')
    q.toInteger() * p.toBigDecimal()               // throws NumberFormatException on bad data
}

// 1. Fail fast: stop at the first error (safe when partial output is worse than none)
try {
    def totals = rows.collect(lineTotal)
} catch (NumberFormatException e) {
    println "fail fast   : stopped, ${e.message}"
}

// 2. Collect and continue: keep good rows, record bad ones with a reason
def good = [], bad = []
for (row in rows) {
    try { good << lineTotal(row) }
    catch (NumberFormatException e) { bad << "${row} (${e.message})" }
}
println "collect     : ${good.size()} good ${good}, ${bad.size()} bad"

// 3. Substitute a default: only when a default is genuinely acceptable
def withDefaults = rows.collect { row ->
    try { lineTotal(row) } catch (NumberFormatException e) { 0.00 }
}
println "default 0.00: ${withDefaults}"

// An error budget combines 2 and 1: continue, but stop if too many records fail
def errorRate = bad.size() / rows.size()
println "error rate ${(errorRate * 100).setScale(0)}%: " +
        (errorRate > 0.25 ? 'ABORT - too many bad records' : 'OK to continue')
