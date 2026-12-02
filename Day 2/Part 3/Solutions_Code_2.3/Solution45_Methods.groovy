// Solution45_Methods.groovy
// Activity 45: Write small, reusable methods for payment data.
import java.math.RoundingMode

// Step 1: Parse an amount: return a BigDecimal, or the default when the text is not a number
BigDecimal parseAmount(String text, BigDecimal defaultValue = null) {
    text?.trim()?.isBigDecimal() ? text.trim().toBigDecimal() : defaultValue
}

// Step 2: Convert to GBP with a rates map; returns null for an unknown currency
BigDecimal toGbp(BigDecimal amount, String currency, Map<String, BigDecimal> rates) {
    def rate = rates[currency]
    rate == null ? null : (amount * rate).setScale(2, RoundingMode.HALF_UP)
}

// Step 3: Named arguments: format a money value with options
String money(Map opts = [:], BigDecimal amount) {
    def symbol = opts.currency ?: 'GBP'
    def width  = opts.width ?: 0
    "${symbol} ${String.format('%,.2f', amount)}".padLeft(width)
}

// Step 4: Return several results at once in a Map
Map summarise(List<BigDecimal> amounts) {
    [count: amounts.size(),
     total: amounts.sum() ?: 0.00,
     average: amounts ? (amounts.sum() / amounts.size()).setScale(2, RoundingMode.HALF_UP) : 0.00]
}

// Step 5: Use the methods together on the payments file
def rates = [GBP: 1.00, EUR: 0.86, USD: 0.79]
def gbpAmounts = []
for (f in new File('data/payments.csv').readLines().drop(1)*.split(',', -1)) {
    def amount = parseAmount(f[3])
    def gbp = amount == null ? null : toGbp(amount, f[4], rates)
    if (gbp != null && gbp > 0) gbpAmounts << gbp
    println "${f[0]} ${f[3].padLeft(8)} ${f[4]} -> ${gbp == null ? 'not converted' : money(gbp, width: 14)}"
}
def s = summarise(gbpAmounts)
println "count ${s.count}, total ${money(s.total)}, average ${money(s.average)}"
println "parseAmount('abc', 0.00) = ${parseAmount('abc', 0.00)}"
