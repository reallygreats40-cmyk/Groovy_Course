// Activity33_IfElse.groovy
// Activity 33: Classify claims with if / else if / else and guard clauses.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

for (c in claims) {
    // Step 1: Guard clause - if c.amount is blank, print "<id>: skipped, no amount"
    //         and continue; otherwise convert it to BigDecimal
    // TODO


    // Step 2: Amount band with an if / else if / else chain:
    //         below 50 small, below 250 medium, below 1000 large, otherwise very large
    // TODO


    // Step 3: Receipt check - over 25 and c.receipt != 'Y' -> 'RECEIPT MISSING'
    // TODO


    // Step 4: Seniority with a ternary: grade in ['G4', 'G5'] -> 'senior', else 'staff'
    // TODO


    // Step 5: Print id, amount, band, seniority and the receipt note on one line
    // TODO

}
