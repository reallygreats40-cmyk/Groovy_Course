// Activity46_UtilityClass.groovy
// Activity 46: Collect reusable payment methods into a type-checked utility class.
import groovy.transform.CompileStatic
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: @CompileStatic class PaymentUtils with static methods
// TODO: @CompileStatic
//       class PaymentUtils {

    // Step 2: static BigDecimal parseAmount(String text)  -> null if not a number
    //         static LocalDate parseDate(String text)     -> null if invalid (catch the exception)

    // Step 3: overloaded format methods:
    //         static String format(BigDecimal amount)                    -> 'GBP ...'
    //         static String format(BigDecimal amount, String currency)   -> '<currency> 1,234.50' or 'n/a'

    // Step 4: static List<String> problems(String[] f, Set<String> currencies)
    //         amount not a number / not positive, invalid date,
    //         unknown currency <code>, missing reference

// TODO: }


// Step 5: For each payment row, print id, formatted amount and 'ok' or the problems
def currencies = ['GBP', 'EUR', 'USD'] as Set
// TODO

