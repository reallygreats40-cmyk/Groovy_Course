// Activity35_Loops.groovy
// Activity 35: Use for, while, break, continue and labelled loops.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: for-in with break - find the first claim of 1000 or more, then stop
// TODO


// Step 2: for-in with continue - total of Sales claims that have an amount
// TODO


// Step 3: classic for with a step: for (int start = 0; start < claims.size(); start += 5)
//         print each batch of up to 5 claim ids: claims[start..<end]*.claim_id
// TODO


// Step 4: while - go through the claims in order, approving each claim that still
//         fits within a 500.00 budget, until the budget is used or the list ends
// TODO


// Step 5: labelled break - nested loops over pairs of claims; print the first pair
//         with the same employee, amount and date, then break out of BOTH loops
// TODO

