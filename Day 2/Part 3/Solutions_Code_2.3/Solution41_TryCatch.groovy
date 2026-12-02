// Solution41_TryCatch.groovy
// Activity 41: Convert amounts and dates, catching the exceptions bad values cause.
import java.time.LocalDate
import java.time.format.DateTimeParseException

def rows = new File('data/payments.csv').readLines().drop(1)*.split(',', -1)
def badAmounts = 0, badDates = 0

for (f in rows) {
    // Step 1: Convert the amount; catch NumberFormatException and report it
    BigDecimal amount = null
    try {
        amount = new BigDecimal(f[3])
    } catch (NumberFormatException e) {
        badAmounts++
        println "${f[0]}: amount '${f[3]}' is not a number"
    }

    // Step 2: Parse the date; catch DateTimeParseException and show its message
    LocalDate date = null
    try {
        date = LocalDate.parse(f[1])
    } catch (DateTimeParseException e) {
        badDates++
        println "${f[0]}: ${e.message}"
    }

    // Step 3: Print the converted values when both succeeded
    if (amount != null && date != null) {
        println "${f[0]}: ${date} ${date.dayOfWeek.toString().take(3)} ${amount} ${f[4]}"
    }
}

// Step 4: Summary of the problems found
println "bad amounts ${badAmounts}, bad dates ${badDates}, rows ${rows.size()}"

// Step 5: Multi-catch: one block for two kinds of problem in a calculation
for (pair in [['300.00', '0'], ['300.00', 'x'], ['300.00', '4']]) {
    try {
        def share = new BigDecimal(pair[0]) / new BigDecimal(pair[1])
        println "300.00 / ${pair[1]} = ${share}"
    } catch (ArithmeticException | NumberFormatException e) {
        println "300.00 / '${pair[1]}' failed: ${e.class.simpleName}"
    }
}
