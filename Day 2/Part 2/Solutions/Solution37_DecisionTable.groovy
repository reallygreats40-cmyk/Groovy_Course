// Solution37_DecisionTable.groovy
// Activity 37: Route each claim to an approver using an ordered decision table.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: The approval rules, most specific first; the first match wins
def approvalRules = [
    [name: 'equipment to IT',     approver: 'IT Manager',
     when: { c, amt -> c.category == 'Equipment' }],
    [name: 'over 1000',           approver: 'Finance Director',
     when: { c, amt -> amt > 1000 }],
    [name: 'gifts to compliance', approver: 'Compliance',
     when: { c, amt -> c.category == 'Gifts' }],
    [name: 'over 250',            approver: 'Department Head',
     when: { c, amt -> amt > 250 }],
    [name: 'senior, small amount', approver: 'Budget Holder',
     when: { c, amt -> c.grade in ['G4', 'G5'] && amt <= 100 }],
    [name: 'default',             approver: 'Line Manager',
     when: { c, amt -> true }]
]

def countByApprover = [:]
for (c in claims) {

    // Step 2: Skip claims without an amount
    if (!c.amount) { println "${c.claim_id}: no amount, not routed"; continue }
    def amount = c.amount.toBigDecimal()

    // Step 3: Find the first rule whose condition is true
    def rule = approvalRules.find { it.when(c, amount) }

    // Step 4: Count claims per approver
    countByApprover[rule.approver] = (countByApprover[rule.approver] ?: 0) + 1

    // Step 5: Print the routing decision and the rule that made it
    println "${c.claim_id} ${amount.toString().padLeft(8)} -> ${rule.approver.padRight(17)} (${rule.name})"
}
println "claims per approver: ${countByApprover}"
