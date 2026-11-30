// Activity14_OperatorsAndTruth.groovy
// Activity 14: Use comparison operators, Groovy truth and 'in'
// to band customers by credit limit.

def records = new File('data/customers.csv').readLines().drop(1)

for (record in records) {
    def f = record.split(',', -1)
    def limitText = f[6].trim()

    // Step 1: Use Groovy truth to detect a blank limit
    // TODO: if (!limitText) { print a message; continue }


    // Step 2: Use ! and isBigDecimal() to detect a limit that is not a number
    // TODO: print a message and continue; otherwise def limit = limitText.toBigDecimal()


    // Step 3: Band the limit with comparison operators:
    //         0 -> none, below 1000 -> low, below 3000 -> medium, otherwise high
    // TODO: a chained ternary  cond ? a : cond ? b : ...


    // Step 4: Compare with the standard limit 2500 using <=>
    // TODO: ['below', 'equal to', 'above'][(limit <=> 2500) + 1]


    // Step 5: Use 'in' with a list to check the region (f[5], cleaned)
    // TODO: region in ['North', 'South', 'East', 'West'], then print one line

}

// Finally: print 0 and '0' used as conditions, and explain the difference
// TODO

