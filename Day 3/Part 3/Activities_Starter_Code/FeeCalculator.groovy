// FeeCalculator.groovy
// Fee rules: credits are free. A debit costs 0.5% of the amount, but at least 0.30
// and at most 5.00. A debit in a currency other than GBP costs 1.00 more.
// The fee is rounded half up to 2 decimal places.
// WARNING: this version contains THREE bugs. Activity 68 asks you to find and fix them.
class FeeCalculator {

    static final BigDecimal RATE = 0.005
    static final BigDecimal MIN_FEE = 0.30
    static final BigDecimal MAX_FEE = 5.00
    static final BigDecimal FOREIGN_CHARGE = 1.00

    static BigDecimal fee(Map t) {
        if (t.type == 'credit') return 0.00
        BigDecimal base = t.amount * RATE
        base = [[base, MIN_FEE].min(), MAX_FEE].max()          // keep the fee between min and max
        if (t.currency == 'GBP') base += FOREIGN_CHARGE        // extra charge for other currencies
        base.setScale(2)                                       // 2 decimal places
    }
}
