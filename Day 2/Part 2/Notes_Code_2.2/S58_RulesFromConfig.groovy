// S58_RulesFromConfig.groovy
// Keep rule VALUES in a file, so they can change without changing code.
// data/discount_rules.csv: customer_type, min_amount, max_amount, rate

def rules = new File('data/discount_rules.csv').readLines().drop(1).collect { line ->
    def f = line.split(',')
    [type: f[0], min: f[1].toBigDecimal(), max: f[2].toBigDecimal(), rate: f[3].toBigDecimal()]
}
println "Loaded ${rules.size()} rules for ${rules*.type.unique()}"

def rateFor = { String type, BigDecimal amount ->
    def rule = rules.find { it.type == type && amount >= it.min && amount <= it.max }
    rule ? rule.rate : 0.00                     // no rule for this type: no discount
}

for (o in [['trade', 650.00], ['trade', 120.00], ['retail', 1500.00], ['staff', 300.00]]) {
    def (type, amount) = o
    def rate = rateFor(type, amount)
    def net = (amount * (1 - rate)).setScale(2, java.math.RoundingMode.HALF_UP)
    println "${type.padRight(6)} ${amount.toString().padLeft(7)}  rate ${rate}  pay ${net}"
}

// Sanity check on the configuration itself: ranges of one type must not overlap
for (type in rules*.type.unique()) {
    def ranges = rules.findAll { it.type == type }.sort { it.min }
    for (i in 1..<ranges.size()) {
        if (ranges[i].min <= ranges[i - 1].max) println "WARNING: overlapping ranges for ${type}"
    }
}
println 'Configuration checked'
