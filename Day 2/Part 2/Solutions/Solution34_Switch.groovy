// Solution34_Switch.groovy
// Activity 34: Use switch statements and switch expressions on claim fields.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

for (c in claims) {
    // Step 1: Switch expression: per-claim limit for each category
    def limit = switch (c.category) {
        case ['Meals', 'Gifts']     -> 50.00          // a list case matches either value
        case 'Accommodation'        -> 150.00
        case ['Travel', 'Equipment'] -> 500.00
        case 'Training'             -> 1000.00
        default                     -> 0.00
    }

    // Step 2: Classic switch on the amount using closure cases
    //         (closure cases work for decimals; integer ranges do not)
    def amount = c.amount ? c.amount.toBigDecimal() : null
    def band
    switch (amount) {
        case null:              band = 'missing'; break
        case { it <= limit }:   band = 'within limit'; break
        case { it <= limit * 1.2 }: band = 'up to 20% over'; break
        default:                band = 'well over limit'
    }

    // Step 3: Switch on the claim id with a regex case
    def idOk
    switch (c.claim_id) {
        case ~/E\d{3}/: idOk = true; break
        default:        idOk = false
    }

    // Step 4: Switch with a list case: departments that need a cost code
    def needsCode = switch (c.department) {
        case ['IT', 'Finance'] -> 'cost code needed'
        default                -> ''
    }

    // Step 5: Print the results
    println "${c.claim_id} ${c.category.padRight(13)} limit ${limit.toString().padLeft(7)} " +
            "${band.padRight(15)} id ok: ${idOk}  ${needsCode}"
}
