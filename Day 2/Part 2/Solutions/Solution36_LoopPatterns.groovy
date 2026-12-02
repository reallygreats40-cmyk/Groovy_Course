// Solution36_LoopPatterns.groovy
// Activity 36: Loop patterns for pipelines, and control flow inside closures.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: Detect duplicates in one pass with a Set of "seen" keys
def seen = [] as Set
def duplicates = []
for (c in claims) {
    def key = "${c.employee}|${c.claim_date}|${c.category}|${c.amount}"
    if (!seen.add(key)) duplicates << c.claim_id      // add() is false if already seen
}
println "duplicates: ${duplicates}"

// Step 2: return inside each { } skips only that element (it acts like continue)
def withAmount = 0
claims.each { c ->
    if (!c.amount) return
    withAmount++
}
println "claims with an amount: ${withAmount}"

// Step 3: Stop early with find / any instead of trying to break out of each
def firstNoReceipt = claims.find { it.receipt == 'N' && it.amount && it.amount.toBigDecimal() > 25 }
println "first claim over 25 without receipt: ${firstNoReceipt?.claim_id}"
println "any Gifts claims? ${claims.any { it.category == 'Gifts' }}"

// Step 4: Remove unwanted records safely: removeIf on a COPY of the list
def clean = new ArrayList(claims)
clean.removeIf { !it.amount || it.claim_id in duplicates }
println "after removing blanks and duplicates: ${clean.size()} of ${claims.size()}"

// Step 5: An accumulating loop that produces a running total per claim
def running = 0.00
for (c in clean) {
    running += c.amount.toBigDecimal()
    println "  ${c.claim_id} ${c.amount.padLeft(8)}  running total ${running.toString().padLeft(8)}"
}
