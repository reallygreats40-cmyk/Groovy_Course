// Solution38_ValidationRules.groovy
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

// Step 1: Rules as maps: level, message, and a test that is TRUE when the claim is fine
def amountOf = { c -> c.amount?.isBigDecimal() ? c.amount.toBigDecimal() : null }
def rules = [
    [level: 'ERROR', message: 'amount missing',
     test: { c -> amountOf(c) != null }],
    [level: 'ERROR', message: 'unknown category',
     test: { c -> c.category in limits }],
    [level: 'ERROR', message: 'receipt required over 25.00',
     test: { c -> amountOf(c) == null || amountOf(c) <= 25 || c.receipt == 'Y' }],
    [level: 'WARN',  message: 'over category limit',
     test: { c -> amountOf(c) == null || amountOf(c) <= (limits[c.category] ?: 0) }],
    [level: 'WARN',  message: 'claim dated at a weekend',
     test: { c -> !(LocalDate.parse(c.claim_date).dayOfWeek in [DayOfWeek.SATURDAY, DayOfWeek.SUNDAY]) }]
]

def statusCount = [:]
for (c in claims) {

    // Step 2: Collect the rules this claim fails
    def failed = rules.findAll { !it.test(c) }

    // Step 3: Decide the status: any ERROR -> REJECT, any WARN -> REVIEW, else APPROVE
    def status = failed.any { it.level == 'ERROR' } ? 'REJECT' :
                 failed                             ? 'REVIEW' : 'APPROVE'

    // Step 4: Count statuses
    statusCount[status] = (statusCount[status] ?: 0) + 1

    // Step 5: Print the claim, its status and its problems
    def problems = failed.collect { "${it.level}: ${it.message}" }.join('; ')
    println "${c.claim_id} ${status.padRight(7)} ${problems}"
}
println "status counts: ${statusCount}"
