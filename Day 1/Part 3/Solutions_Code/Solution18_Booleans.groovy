// Solution18_Booleans.groovy
// Activity 18: Normalise refund flags into true, false or unknown (null).

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: The spellings that mean yes and no in this file
def yesValues = ['y', 'yes', 'true', '1']
def noValues  = ['n', 'no', 'false', '0']

def refundedCount = 0, keptCount = 0, unknownCount = 0
for (record in records) {
    def f = record.split(',', -1)
    def raw = f[5]

    // Step 2: Map the raw flag to Boolean true / false / null
    def key = raw.trim().toLowerCase()
    Boolean refunded = key in yesValues ? true : key in noValues ? false : null

    // Step 3: Count each outcome (test null first: null is also "false")
    if (refunded == null) unknownCount++
    else if (refunded)    refundedCount++
    else                  keptCount++

    // Step 4: Compare with String.toBoolean(), which only knows true/y/1
    def builtIn = raw.toBoolean()
    def note = (refunded != null && builtIn != refunded) ? '  <- toBoolean() disagrees' : ''
    println "${f[0]} '${raw}'".padRight(14) + "-> ${refunded}${note}"
}

// Step 5: Summary
println "refunded ${refundedCount}, not refunded ${keptCount}, unknown ${unknownCount}"
