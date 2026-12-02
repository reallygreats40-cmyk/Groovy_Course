// Activity45_Methods.groovy
// Activity 45: Write small, reusable methods for payment data.
import java.math.RoundingMode

// Step 1: BigDecimal parseAmount(String text, BigDecimal defaultValue = null)
//         returns the trimmed text as BigDecimal, or defaultValue if it is not a number
// TODO


// Step 2: BigDecimal toGbp(BigDecimal amount, String currency, Map<String, BigDecimal> rates)
//         returns amount x rate rounded to 2 places, or null for an unknown currency
// TODO


// Step 3: String money(Map opts = [:], BigDecimal amount) with named options
//         currency (default 'GBP') and width (default 0, used with padLeft)
// TODO


// Step 4: Map summarise(List<BigDecimal> amounts) returning [count:, total:, average:]
// TODO


// Step 5: Use the methods on data/payments.csv with these rates; collect positive GBP
//         amounts, print each row (money(gbp, width: 14)), then the summary
def rates = [GBP: 1.00, EUR: 0.86, USD: 0.79]
// TODO

