// Activity38_ValidationRules.groovy
// Activity 38: Apply validation rules with severities and decide each claim's status.
import java.time.DayOfWeek
import java.time.LocalDate

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}
def limits = [Meals: 50.00, Travel: 500.00, Accommodation: 150.00,
              Equipment: 500.00, Training: 1000.00, Gifts: 50.00]

// Step 1: Rules as maps: [level:, message:, test: { c -> true when the claim is fine }]
//         ERROR amount missing; ERROR unknown category; ERROR receipt required over 25.00;
//         WARN over category limit; WARN claim dated at a weekend
def amountOf = { c -> c.amount?.isBigDecimal() ? c.amount.toBigDecimal() : null }
// TODO: def rules = [ ... ]

def statusCount = [:]
for (c in claims) {
    // Step 2: Collect the rules this claim fails: rules.findAll { !it.test(c) }
    // TODO


    // Step 3: Status: any ERROR -> REJECT, any WARN -> REVIEW, otherwise APPROVE
    // TODO


    // Step 4: Count statuses in statusCount
    // TODO


    // Step 5: Print the claim id, status and the failed messages joined with '; '
    // TODO

}
// TODO: print statusCount
