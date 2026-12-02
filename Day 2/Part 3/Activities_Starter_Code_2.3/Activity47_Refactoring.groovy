// Activity47_Refactoring.groovy
// Activity 47: This script WORKS, but it is one long block. Refactor it into methods
// with one job each, so that the output stays exactly the same:
//   Step 1: loadRates(path) and loadRows(path)
//   Step 2: reasonToReject(String[] f, Map rates) returning a reason or null
//   Step 3: convert(rows, rates, Closure onReject) calling onReject(id, reason)
//   Step 4: totalsByPayer(payments) and printReport(totals)
//   Step 5: a short main flow that calls the methods in order
// Run it first and note the output; compare after each step.

def rates = [:]
for (line in new File('data/fx_rates.csv').readLines().drop(1)) {
    def f = line.split(',')
    rates[f[0]] = f[1].toBigDecimal()
}
def rejected = []
def payments = []
for (f in new File('data/payments.csv').readLines().drop(1)*.split(',', -1)) {
    if (!f[3].isBigDecimal()) { rejected << "${f[0]} (amount not a number)"; continue }
    if (f[3].toBigDecimal() <= 0) { rejected << "${f[0]} (amount not positive)"; continue }
    if (!(f[1] ==~ /\d{4}-\d{2}-\d{2}/)) { rejected << "${f[0]} (bad date format)"; continue }
    if (!rates.containsKey(f[4])) { rejected << "${f[0]} (unknown currency ${f[4]})"; continue }
    def gbp = (f[3].toBigDecimal() * rates[f[4]]).setScale(2, java.math.RoundingMode.HALF_UP)
    payments << [id: f[0], payer: f[2], gbp: gbp]
}
def totals = [:]
for (p in payments) totals[p.payer] = (totals[p.payer] ?: 0) + p.gbp
totals = totals.sort()
for (e in totals) println "${e.key.padRight(16)} ${String.format('%10.2f', e.value)}"
println "${'TOTAL'.padRight(16)} ${String.format('%10.2f', totals.values().sum())}"
println "rejected: ${rejected}"
