// Activity39_RulesFromConfig.groovy
// Activity 39: Load category limits from a configuration file and apply them.

def lines  = new File('data/claims.csv').readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()     // one map per line
}

// Step 1: Load data/category_limits.csv into a map:
//         category -> [limit: BigDecimal, receiptOver: BigDecimal]
def config = [:]
// TODO


// Step 2: Check the configuration: any limit <= 0 or receiptOver < 0 is invalid;
//         print an error on System.err and exit with code 2
// TODO


// Step 3: For each claim with an amount, look up its rule (skip unknown categories)
//         and cap the payable amount at the limit: [amount, rule.limit].min()
def totalClaimed = 0.00, totalPayable = 0.00
// TODO

    // Step 4: Receipt rule from the file: if amount > receiptOver and no receipt,
    //         nothing is payable; print claimed, payable and a note
    // TODO


// Step 5: Print the totals claimed and payable, and the saving
// TODO

