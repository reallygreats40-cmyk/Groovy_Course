// S60_TryCatch.groovy
// An exception stops normal flow. try/catch lets the program respond instead
// of crashing, for example by rejecting one bad value and carrying on.
import java.time.LocalDate
import java.time.format.DateTimeParseException

def values = ['42', '12x', '', '7']
for (v in values) {
    try {
        def n = v.toInteger()                       // may throw
        println "'${v}' -> ${n}"
    } catch (NumberFormatException e) {
        println "'${v}' -> not a whole number (${e.message})"
    }
}

// Several catch blocks: the FIRST one whose type matches is used,
// so put specific exception types before general ones
for (d in ['2026-11-04', '2026-11-31', null]) {
    try {
        println "parsed ${LocalDate.parse(d)}"
    } catch (DateTimeParseException e) {
        println "bad date '${d}': ${e.message}"
    } catch (NullPointerException e) {
        println 'no date given'
    }
}

// One catch block for several types (multi-catch)
try {
    def amount = new BigDecimal('1,250.00')         // the comma makes this fail
} catch (NumberFormatException | ArithmeticException e) {
    println "amount problem: ${e.class.simpleName}"
}
