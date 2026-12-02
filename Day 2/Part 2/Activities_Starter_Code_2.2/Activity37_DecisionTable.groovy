// Activity37_DecisionTable.groovy
// Activity 37: Route each claim to an approver using an ordered decision table.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: The approval rules, most specific first; the first match wins.
//         Each rule: [name:, approver:, when: { c, amt -> condition }]
//         1 Equipment -> IT Manager            2 amount > 1000 -> Finance Director
//         3 Gifts -> Compliance                4 amount > 250 -> Department Head
//         5 grade G4/G5 and amount <= 100 -> Budget Holder
//         6 default (always true) -> Line Manager
// TODO: def approvalRules = [ ... ]

def countByApprover = [:]
for (c in claims) {
    // Step 2: Skip claims without an amount (print a message)
    // TODO


    // Step 3: Find the first rule whose condition is true: approvalRules.find { it.when(c, amount) }
    // TODO


    // Step 4: Count claims per approver in countByApprover
    // TODO


    // Step 5: Print the routing decision and the name of the rule that made it
    // TODO

}
// TODO: print countByApprover
