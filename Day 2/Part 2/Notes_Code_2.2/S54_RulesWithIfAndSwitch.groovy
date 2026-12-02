// S54_RulesWithIfAndSwitch.groovy
// One business rule written two ways. Rule: discount rate for an order.
//   Trade customers: 10% from 500, 5% from 100.  Retail: 5% from 1000.
//   Any order flagged 'promo' gets at least 5%.

BigDecimal discountIf(String type, BigDecimal amount, boolean promo) {
    def rate = 0.00
    if (type == 'trade') {
        if (amount >= 500)      rate = 0.10
        else if (amount >= 100) rate = 0.05
    } else if (type == 'retail' && amount >= 1000) {
        rate = 0.05
    }
    if (promo && rate < 0.05) rate = 0.05
    return rate
}

BigDecimal discountSwitch(String type, BigDecimal amount, boolean promo) {
    def rate = switch (type) {
        case 'trade'  -> amount >= 500 ? 0.10 : amount >= 100 ? 0.05 : 0.00
        case 'retail' -> amount >= 1000 ? 0.05 : 0.00
        default       -> 0.00
    }
    return promo ? [rate, 0.05].max() : rate
}

def cases = [['trade', 650.00, false], ['trade', 120.00, false], ['trade', 60.00, true],
             ['retail', 1500.00, false], ['retail', 300.00, false], ['staff', 300.00, true]]
for (c in cases) {
    def (t, a, p) = c
    println "${t.padRight(6)} ${a.toString().padLeft(7)} ${p ? 'promo' : '     '} " +
            "if ${discountIf(t, a, p)} | switch ${discountSwitch(t, a, p)}"
}
