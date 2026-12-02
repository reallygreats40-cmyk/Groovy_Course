// Solution39_RulesFromConfig.groovy
// Activity 39: Load category limits from a configuration file and apply them.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: Load data/category_limits.csv into a map: category -> [limit:, receiptOver:]
def config = [:]
for (line in new File('data/category_limits.csv').readLines().drop(1)) {
    def f = line.split(',')
    config[f[0]] = [limit: f[1].toBigDecimal(), receiptOver: f[2].toBigDecimal()]
}
println "limits loaded for ${config.keySet()}"

// Step 2: Check the configuration before using it
def configProblems = config.findAll { cat, v -> v.limit <= 0 || v.receiptOver < 0 }
if (configProblems) {
    System.err.println "ERROR: invalid limits for ${configProblems.keySet()}"
    System.exit(2)
}

// Step 3: Apply the limits: the amount payable is capped at the limit
def totalClaimed = 0.00, totalPayable = 0.00
for (c in claims) {
    if (!c.amount) continue
    def amount = c.amount.toBigDecimal()
    def rule = config[c.category]
    if (!rule) { println "${c.claim_id}: no limits configured for ${c.category}"; continue }
    def payable = [amount, rule.limit].min()

    // Step 4: Receipt rule from the file: a receipt is needed above receiptOver
    def receiptOk = amount <= rule.receiptOver || c.receipt == 'Y'
    if (!receiptOk) payable = 0.00

    totalClaimed += amount
    totalPayable += payable
    def note = !receiptOk ? 'no receipt: nothing payable' : payable < amount ? "capped at ${rule.limit}" : ''
    println "${c.claim_id} ${c.category.padRight(13)} claimed ${amount.toString().padLeft(8)} " +
            "payable ${payable.toString().padLeft(8)}  ${note}"
}

// Step 5: Totals
println "claimed ${totalClaimed}, payable ${totalPayable}, saving ${totalClaimed - totalPayable}"
