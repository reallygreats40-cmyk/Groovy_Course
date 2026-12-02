// Solution44_ErrorStrategies.groovy
// Activity 44: Choose an error strategy with an argument: failfast or collect,
// and stop either way if the error rate exceeds a budget.
// Arguments (optional): [mode: failfast | collect] [maxErrorRate, e.g. 0.30]

// Step 1: A custom exception for aborting the run
class PipelineAbortedException extends RuntimeException {
    PipelineAbortedException(String message) { super(message) }
}

def mode = args.length > 0 ? args[0] : 'collect'
def maxErrorRate = args.length > 1 ? args[1].toBigDecimal() : 0.30
println "mode ${mode}, error budget ${maxErrorRate * 100}%"

def rows = new File('data/payments.csv').readLines().drop(1)*.split(',', -1)
def parse = { String[] f ->
    def amount = new BigDecimal(f[3])                                  // may throw
    if (amount <= 0) throw new IllegalArgumentException("${f[0]}: amount must be positive")
    java.time.LocalDate.parse(f[1])                                    // may throw
    [id: f[0], amount: amount]
}

def good = [], errors = []
def aborted = false
try {
    for (f in rows) {
        try {
            good << parse(f)
        } catch (RuntimeException e) {
            // Step 2: failfast re-throws at once; collect records the error and continues
            if (mode == 'failfast') throw new PipelineAbortedException("first error at ${f[0]}: ${e.message}")
            errors << "${f[0]}: ${e.class.simpleName}"
        }
    }
    // Step 3: The error budget applies in collect mode
    def rate = errors.size() / rows.size()
    if (rate > maxErrorRate) {
        throw new PipelineAbortedException("error rate ${(rate * 100).setScale(0)}% exceeds budget")
    }
    // Step 4: Normal completion
    println "OK: ${good.size()} good, ${errors.size()} errors ${errors}"
} catch (PipelineAbortedException e) {
    System.err.println "ABORTED: ${e.message}"
    aborted = true                      // exit AFTER finally: System.exit() would skip it
} finally {
    // Step 5: Always report how far the run got
    println "processed ${good.size() + errors.size()} of ${rows.size()} rows"
}
if (aborted) System.exit(3)
