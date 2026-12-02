// S67_UtilityClass.groovy
// Group related, reusable methods as static methods of a class.
// @CompileStatic checks types at compile time and runs faster.
import groovy.transform.CompileStatic
import java.math.RoundingMode

@CompileStatic
class Money {
    static BigDecimal parse(String text) {                // null instead of an exception
        String t = text?.replaceAll(/[^\d.\-]/, '')
        t && t.isBigDecimal() ? t.toBigDecimal().setScale(2, RoundingMode.HALF_UP) : null
    }
    static String format(BigDecimal amount) {             // overloaded: one parameter ...
        format(amount, 'GBP')
    }
    static String format(BigDecimal amount, String currency) {   // ... or two
        amount == null ? 'n/a' : "${currency} ${String.format('%,.2f', amount)}".toString()
    }
    static BigDecimal percentOf(BigDecimal part, BigDecimal whole) {
        whole ? (part * 100 / whole).setScale(1, RoundingMode.HALF_UP) : 0.0
    }
}

for (raw in ['GBP 1,250.5', ' 89.99 ', 'abc', null]) {
    println "${String.valueOf(raw).padRight(12)} -> ${Money.format(Money.parse(raw))}"
}
println Money.format(300.00, 'EUR')
println "${Money.percentOf(42.50, 170.00)}%"
