// Activity36_LoopPatterns.groovy
// Activity 36: Loop patterns for pipelines, and control flow inside closures.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: Detect duplicates in one pass: build a key from employee, date,
//         category and amount; seen.add(key) returns false for a repeat
def seen = [] as Set
def duplicates = []
// TODO


// Step 2: Count claims with an amount using each { }; use return to skip blanks
// TODO


// Step 3: Use find for the first claim over 25 without a receipt, and any
//         to ask whether there are Gifts claims (instead of breaking out of each)
// TODO


// Step 4: Copy the list (new ArrayList(claims)) and use removeIf to drop
//         claims with no amount and the duplicates
// TODO


// Step 5: A loop that prints each remaining claim with a running total
// TODO

