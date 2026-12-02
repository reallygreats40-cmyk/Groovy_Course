// Solution46_UtilityClass.groovy
// Activity 46: Collect reusable payment methods into a type-checked utility class.
// (In a real project this class would live in its own file, PaymentUtils.groovy.)
import groovy.transform.CompileStatic
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: A class of static methods, checked at compile time
@CompileStatic
class PaymentUtils {
    // Step 2: Parsing methods that return null instead of throwing
    static BigDecimal parseAmount(String text) {
        String t = text?.trim()
        t && t.isBigDecimal() ? t.toBigDecimal() : null
    }
    static LocalDate parseDate(String text) {
        try { return LocalDate.parse(text) }
        catch (DateTimeParseException e) { return null }
    }
    // Step 3: Overloaded format methods: default currency, or a given one
    static String format(BigDecimal amount) { format(amount, 'GBP') }
    static String format(BigDecimal amount, String currency) {
        amount == null ? 'n/a' : (currency + ' ' + String.format('%,.2f', amount))
    }
    // Step 4: A validation method that returns a list of problems (empty = valid)
    static List<String> problems(String[] f, Set<String> currencies) {
        List<String> p = []
        BigDecimal amount = parseAmount(f[3])
        if (amount == null)         p << 'amount not a number'
        else if (amount <= 0)       p << 'amount not positive'
        if (parseDate(f[1]) == null) p << 'invalid date'
        if (!currencies.contains(f[4])) p << "unknown currency ${f[4]}".toString()
        if (!f[5])                  p << 'missing reference'
        p
    }
}

// Step 5: Use the class from the script
def currencies = ['GBP', 'EUR', 'USD'] as Set
for (f in new File('data/payments.csv').readLines().drop(1)*.split(',', -1)) {
    def p = PaymentUtils.problems(f as String[], currencies)
    def shown = PaymentUtils.format(PaymentUtils.parseAmount(f[3]), f[4])
    println "${f[0]} ${shown.padRight(14)} ${p ? 'PROBLEMS: ' + p.join(', ') : 'ok'}"
}
