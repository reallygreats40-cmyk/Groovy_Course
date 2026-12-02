// Solution33_IfElse.groovy
// Activity 33: Classify claims with if / else if / else and guard clauses.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

for (c in claims) {
    // Step 1: Guard clause - skip claims with no amount, with a message
    if (!c.amount) {
        println "${c.claim_id}: skipped, no amount"
        continue
    }
    def amount = c.amount.toBigDecimal()

    // Step 2: Amount band with an if / else if / else chain
    def band
    if (amount < 50)        band = 'small'
    else if (amount < 250)  band = 'medium'
    else if (amount < 1000) band = 'large'
    else                    band = 'very large'

    // Step 3: Receipt check - a receipt is needed for amounts over 25
    def receiptNote = ''
    if (amount > 25 && c.receipt != 'Y') {
        receiptNote = 'RECEIPT MISSING'
    }

    // Step 4: Senior grades (G4, G5) are marked with a ternary expression
    def seniority = c.grade in ['G4', 'G5'] ? 'senior' : 'staff'

    // Step 5: Print one line per claim
    println "${c.claim_id} ${amount.toString().padLeft(8)} ${band.padRight(10)} " +
            "${seniority.padRight(6)} ${receiptNote}"
}
