// S29_RoundingAndFormatting.groovy
// Cleaning numeric text, rounding correctly, and formatting for people.
import java.math.RoundingMode
import java.text.NumberFormat

// Clean numeric text before converting it
def raw = ' GBP 1,250.50 '
def cleaned = raw.replaceAll(/[^\d.\-]/, '')        // keep digits, point, minus
println "'${raw}' -> '${cleaned}' -> ${cleaned.toBigDecimal()}"

// Rounding modes: HALF_UP rounds .5 up; HALF_EVEN rounds .5 to the even digit
for (v in [2.25, 2.35, 2.45]) {
    println "${v}: HALF_UP ${v.setScale(1, RoundingMode.HALF_UP)}" +
            "  HALF_EVEN ${v.setScale(1, RoundingMode.HALF_EVEN)}"
}

// Scale and trailing zeros
println 2.500.stripTrailingZeros()                 // 2.5
println '1e3'.toBigDecimal()                        // 1E+3
println '1e3'.toBigDecimal().toPlainString()        // 1000 (no exponent)

// Formatting for reports
println String.format('%,.2f', 1234567.891)         // 1,234,567.89
println NumberFormat.getCurrencyInstance(Locale.UK).format(1250.5)
println NumberFormat.getPercentInstance(Locale.UK).format(0.175)
