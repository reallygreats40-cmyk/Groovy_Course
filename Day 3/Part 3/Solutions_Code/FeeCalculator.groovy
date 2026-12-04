// FeeCalculator.groovy (corrected version)
// Fee rules: credits are free. A debit costs 0.5% of the amount, but at least 0.30
// and at most 5.00. A debit in a currency other than GBP costs 1.00 more.
// The fee is rounded half up to 2 decimal places.
import java.math.RoundingMode

class FeeCalculator {

    static final BigDecimal RATE = 0.005
    static final BigDecimal MIN_FEE = 0.30
    static final BigDecimal MAX_FEE = 5.00
    static final BigDecimal FOREIGN_CHARGE = 1.00

    static BigDecimal fee(Map t) {
        if (t.type == 'credit') return 0.00
        BigDecimal base = t.amount * RATE
        base = [[base, MIN_FEE].max(), MAX_FEE].min()          // FIX 1: clamp between min and max
        if (t.currency != 'GBP') base += FOREIGN_CHARGE        // FIX 2: charge only for other currencies
        base.setScale(2, RoundingMode.HALF_UP)                 // FIX 3: give a rounding mode
    }
}
