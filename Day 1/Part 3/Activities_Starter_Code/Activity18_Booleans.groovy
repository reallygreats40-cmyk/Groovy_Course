// Activity18_Booleans.groovy
// Activity 18: Normalise refund flags into true, false or unknown (null).

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: The spellings that mean yes and no in this file
// TODO: def yesValues = ['y', 'yes', 'true', '1']
// TODO: def noValues  = ['n', 'no', 'false', '0']

def refundedCount = 0, keptCount = 0, unknownCount = 0
for (record in records) {
    def f = record.split(',', -1)
    def raw = f[5]

    // Step 2: Map the raw flag (trimmed, lower case) to Boolean true / false / null
    // TODO: Boolean refunded = key in yesValues ? true : key in noValues ? false : null


    // Step 3: Count each outcome (test == null first: null is also "false")
    // TODO


    // Step 4: Compare with raw.toBoolean(); add a note when it disagrees
    //         with your value (ignore unknowns), then print one line
    // TODO

}

// Step 5: Summary
// TODO: refunded, not refunded, unknown

