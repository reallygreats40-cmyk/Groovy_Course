// Activity44_ErrorStrategies.groovy
// Activity 44: Choose an error strategy with an argument: failfast or collect,
// and stop either way if the error rate exceeds a budget.
// Arguments (optional): [mode: failfast | collect] [maxErrorRate, e.g. 0.30]
// Try: (none), then  failfast , then  collect 0.10

// Step 1: A custom exception PipelineAbortedException extends RuntimeException
// TODO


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
// TODO: an outer try { ... } catch (PipelineAbortedException e) { ... } finally { ... }
//   Step 2: inside, loop over rows with an inner try/catch (RuntimeException e):
//           failfast -> throw new PipelineAbortedException(...); collect -> errors << ...
//   Step 3: after the loop, if errors.size() / rows.size() > maxErrorRate, throw
//           PipelineAbortedException
//   Step 4: otherwise print the good and error counts
//   In catch: print "ABORTED: ..." on System.err and set aborted = true
//   Step 5: in finally, print how many rows were processed

// TODO: if (aborted) System.exit(3)   (outside the try: System.exit() skips finally)

