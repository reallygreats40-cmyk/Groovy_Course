// Solution14_OperatorsAndTruth.groovy
// Activity 14: Use comparison operators, ranges and Groovy truth
// to band customers by credit limit.

def records = new File('data/customers.csv').readLines().drop(1)

for (record in records) {
    def f = record.split(',', -1)
    def limitText = f[6].trim()

    // Step 1: Use Groovy truth to detect a blank limit
    if (!limitText) {
        println "${f[0]}: no limit given"
        continue
    }

    // Step 2: Use ! and isBigDecimal() to detect a limit that is not a number
    if (!limitText.isBigDecimal()) {
        println "${f[0]}: '${limitText}' is not a number"
        continue
    }
    def limit = limitText.toBigDecimal()

    // Step 3: Band the limit with comparison operators (not an integer
    //         range: 2500.00 in 1000..<3000 is false because the range
    //         contains only Integer values)
    def band = limit == 0   ? 'none'   :
               limit < 1000 ? 'low'    :
               limit < 3000 ? 'medium' : 'high'

    // Step 4: Compare with the standard limit 2500 using == and <=>
    def standard = 2500
    def vsStandard = ['below', 'equal to', 'above'][(limit <=> standard) + 1]

    // Step 5: Use 'in' with a list to check the region
    def region = f[5].trim().toLowerCase().capitalize()
    def regionOk = region in ['North', 'South', 'East', 'West']
    println "${f[0]}: ${limitText.padRight(8)} band=${band.padRight(7)} " +
            "${vsStandard.padRight(8)} standard | region ok? ${regionOk}"
}

// Note: C004 has limit 0. '0' is a non-empty String (true), but the number 0
// is false in a condition, so test numbers with == or != null, not truth.
println "0 as a condition: ${0 ? 'true' : 'false'}; '0' as a condition: ${'0' ? 'true' : 'false'}"
