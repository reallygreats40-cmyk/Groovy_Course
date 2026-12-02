// Activity34_Switch.groovy
// Activity 34: Use switch statements and switch expressions on claim fields.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

for (c in claims) {
    // Step 1: Switch EXPRESSION giving the limit for c.category:
    //         Meals or Gifts 50.00, Accommodation 150.00, Travel or Equipment 500.00,
    //         Training 1000.00, anything else 0.00   (use case [..] -> value)
    // TODO: def limit = switch (c.category) { ... }


    // Step 2: Classic switch on the amount (null when blank) with closure cases:
    //         null -> 'missing', { it <= limit } -> 'within limit',
    //         { it <= limit * 1.2 } -> 'up to 20% over', default -> 'well over limit'
    // TODO


    // Step 3: Switch on c.claim_id with a regex case ~/E\d{3}/ -> idOk = true
    // TODO


    // Step 4: Switch expression on c.department: ['IT', 'Finance'] -> 'cost code needed'
    // TODO


    // Step 5: Print the results
    // TODO

}
