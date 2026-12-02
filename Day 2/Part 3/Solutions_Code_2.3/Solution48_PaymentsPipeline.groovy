// Solution48_PaymentsPipeline.groovy
// Activity 48: A robust payments pipeline: reusable methods, custom exceptions
// per record, an error budget, finally for reporting, and clear exit codes.
// Arguments (optional): [paymentsFile] [ratesFile] [outputFolder] [maxErrorRate]
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: Exceptions: one for a bad record, one for aborting the whole run
class RecordException extends RuntimeException {
    String recordId
    RecordException(String id, String message, Throwable cause = null) {
        super(message, cause); recordId = id
    }
}
class PipelineException extends RuntimeException {
    int exitCode
    PipelineException(String message, int exitCode) { super(message); this.exitCode = exitCode }
}

// Step 2: Reusable methods
File requireFile(String path) {
    def f = new File(path)
    if (!f.exists()) throw new PipelineException("input not found: ${path}", 1)
    f
}
Map<String, BigDecimal> loadRates(File file) {
    file.readLines().drop(1).collectEntries { line ->
        def f = line.split(',')
        [(f[0]): f[1].toBigDecimal()]
    }
}
Map parsePayment(String[] f, Map rates) {
    BigDecimal amount
    try { amount = new BigDecimal(f[3]) }
    catch (NumberFormatException e) {
        throw new RecordException(f[0], "amount '${f[3]}' is not a number", e)
    }
    if (amount <= 0) throw new RecordException(f[0], "amount ${amount} is not positive")
    LocalDate date
    try { date = LocalDate.parse(f[1]) }
    catch (DateTimeParseException e) {
        throw new RecordException(f[0], "date '${f[1]}' is invalid", e)
    }
    def rate = rates[f[4]]
    if (rate == null) throw new RecordException(f[0], "no exchange rate for ${f[4]}")
    if (!f[5]) throw new RecordException(f[0], 'reference is missing')
    [id: f[0], date: date, payer: f[2], amount: amount, currency: f[4],
     gbp: (amount * rate).setScale(2, RoundingMode.HALF_UP), reference: f[5]]
}
void writeCsv(File file, List<String> header, List<List> rows) {
    file.withWriter { w ->
        w.writeLine header.join(',')
        rows.each { w.writeLine it.join(',') }
    }
}

// Step 3: The run: every record is tried; problems are collected, not fatal
def outDir = new File(args.length > 2 ? args[2] : 'output')
def maxErrorRate = args.length > 3 ? args[3].toBigDecimal() : 0.50
def good = [], bad = [], total = 0
int exitCode = 0
try {
    def rates = loadRates(requireFile(args.length > 1 ? args[1] : 'data/fx_rates.csv'))
    def paymentsFile = requireFile(args.length > 0 ? args[0] : 'data/payments.csv')
    def rows = paymentsFile.readLines().drop(1)*.split(',', -1)
    total = rows.size()
    for (f in rows) {
        try { good << parsePayment(f, rates) }
        catch (RecordException e) { bad << [e.recordId, e.message] }
    }
    // Step 4: Error budget, then outputs
    if (bad.size() / total > maxErrorRate) {
        def msg = "${bad.size()} of ${total} records failed (budget ${maxErrorRate * 100}%)"
        throw new PipelineException(msg, 3)
    }
    outDir.mkdirs()
    writeCsv(new File(outDir, 'payments_gbp.csv'),
             ['payment_id', 'date', 'payer', 'gbp', 'reference'],
             good.collect { [it.id, it.date, it.payer, it.gbp, it.reference] })
    writeCsv(new File(outDir, 'payments_rejected.csv'), ['payment_id', 'reason'], bad)
    good.groupBy { it.payer }.sort().each { payer, list ->
        def sum = String.format('%10.2f', list.sum { it.gbp })
        println "${payer.padRight(16)} ${list.size()} payment(s) ${sum}"
    }
} catch (PipelineException e) {
    System.err.println "ABORTED: ${e.message}"
    exitCode = e.exitCode
} finally {
    // Step 5: Always report, whatever happened
    bad.each { System.err.println "REJECT ${it[0]}: ${it[1]}" }
    println "records ${total}, loaded ${good.size()}, rejected ${bad.size()}, " +
            "total GBP ${good.sum { it.gbp } ?: 0.00}, exit code ${exitCode}"
}
if (exitCode) System.exit(exitCode)
