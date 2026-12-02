// Solution47_Refactoring.groovy
// Activity 47: The monolithic script in the starter file, refactored into
// small methods with one job each. The output is identical.
import java.math.RoundingMode

// Step 1: Loading: one method per input file
Map<String, BigDecimal> loadRates(String path) {
    new File(path).readLines().drop(1).collectEntries { line ->
        def f = line.split(',')
        [(f[0]): f[1].toBigDecimal()]
    }
}
List<String[]> loadRows(String path) {
    new File(path).readLines().drop(1)*.split(',', -1)
}

// Step 2: Validation returns a reason, or null when the row is valid
String reasonToReject(String[] f, Map rates) {
    if (!f[3].isBigDecimal())          return 'amount not a number'
    if (f[3].toBigDecimal() <= 0)      return 'amount not positive'
    if (!(f[1] ==~ /\d{4}-\d{2}-\d{2}/)) return 'bad date format'
    if (!rates.containsKey(f[4]))      return "unknown currency ${f[4]}"
    null
}

// Step 3: Conversion, with a hook closure called for every rejected row
List<Map> convert(List<String[]> rows, Map rates, Closure onReject) {
    def result = []
    for (f in rows) {
        def reason = reasonToReject(f, rates)
        if (reason) { onReject(f[0], reason); continue }
        def gbp = (f[3].toBigDecimal() * rates[f[4]]).setScale(2, RoundingMode.HALF_UP)
        result << [id: f[0], payer: f[2], gbp: gbp]
    }
    result
}

// Step 4: Summarising and reporting are separate methods
Map<String, BigDecimal> totalsByPayer(List<Map> payments) {
    payments.groupBy { it.payer }.collectEntries { p, list -> [p, list.sum { it.gbp }] }.sort()
}
void printReport(Map<String, BigDecimal> totals) {
    totals.each { payer, total -> println "${payer.padRight(16)} ${String.format('%10.2f', total)}" }
    println "${'TOTAL'.padRight(16)} ${String.format('%10.2f', totals.values().sum())}"
}

// Step 5: The main flow now reads like a summary of the job
def rates    = loadRates('data/fx_rates.csv')
def rows     = loadRows('data/payments.csv')
def rejected = []
def payments = convert(rows, rates) { id, reason -> rejected << "${id} (${reason})" }
printReport(totalsByPayer(payments))
println "rejected: ${rejected}"
