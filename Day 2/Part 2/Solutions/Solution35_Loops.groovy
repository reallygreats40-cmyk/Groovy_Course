// Solution35_Loops.groovy
// Activity 35: Use for, while, break, continue and labelled loops.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: for-in with break - find the first claim of 1000 or more, then stop
def firstLarge = null
for (c in claims) {
    if (c.amount && c.amount.toBigDecimal() >= 1000) { firstLarge = c; break }
}
println "first claim >= 1000: ${firstLarge?.claim_id}"

// Step 2: for-in with continue - total of Sales claims that have an amount
def salesTotal = 0.00
for (c in claims) {
    if (c.department != 'Sales') continue
    if (!c.amount) continue
    salesTotal += c.amount.toBigDecimal()
}
println "Sales total: ${salesTotal}"

// Step 3: classic for with a step - process claims in batches of 5
for (int start = 0; start < claims.size(); start += 5) {
    def end = Math.min(start + 5, claims.size())
    println "batch ${start.intdiv(5) + 1}: ${claims[start..<end]*.claim_id}"
}

// Step 4: while - keep approving claims (in file order) until a 500.00 budget is used up
def budget = 500.00, approved = []
def i = 0
while (i < claims.size() && budget > 0) {
    def c = claims[i++]
    if (!c.amount) continue
    def amount = c.amount.toBigDecimal()
    if (amount <= budget) { approved << c.claim_id; budget -= amount }
}
println "approved within budget: ${approved}, remaining ${budget}"

// Step 5: labelled break - find the first pair of identical claims
duplicateSearch:
for (a in 0..<claims.size()) {
    for (b in (a + 1)..<claims.size()) {
        def x = claims[a], y = claims[b]
        if (x.employee == y.employee && x.amount == y.amount && x.claim_date == y.claim_date) {
            println "duplicate: ${x.claim_id} and ${y.claim_id}"
            break duplicateSearch
        }
    }
}
