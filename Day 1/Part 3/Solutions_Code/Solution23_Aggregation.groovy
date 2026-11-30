// Solution23_Aggregation.groovy
// Activity 23: Iterate over records and aggregate totals with maps.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Empty maps for the totals and counts
def revenueByCategory = [:]
def countByChannel    = [:]
def revenueByCustomer = [:]

// Step 2: One pass over the records, skipping invalid amounts and refunds
for (record in records) {
    def f = record.split(',', -1)
    def cleaned = f[4].replaceAll(/[^\d.\-]/, '')
    if (!cleaned.isBigDecimal()) continue
    if (f[5].trim().toLowerCase() in ['y', 'yes', 'true', '1']) continue
    def amount = cleaned.toBigDecimal()

    // Step 3: Accumulate with the "existing value or 0" pattern
    revenueByCategory[f[3]] = (revenueByCategory[f[3]] ?: 0) + amount
    countByChannel[f[6]]    = (countByChannel[f[6]] ?: 0) + 1
    revenueByCustomer[f[2]] = (revenueByCustomer[f[2]] ?: 0) + amount
}

// Step 4: Print each map, iterating over its entries in key order
println 'Revenue by category'
for (e in revenueByCategory.sort()) {
    println "  ${e.key.padRight(9)} ${String.format('%9.2f', e.value)}"
}
println 'Transactions by channel'
for (e in countByChannel.sort()) println "  ${e.key.padRight(9)} ${e.value}"

// Step 5: Find the customer with the highest revenue using a loop
def bestCustomer = null
for (e in revenueByCustomer) {
    if (bestCustomer == null || e.value > revenueByCustomer[bestCustomer]) {
        bestCustomer = e.key
    }
}
println "Top customer: ${bestCustomer} with ${revenueByCustomer[bestCustomer]}"
println "Check: category total ${revenueByCategory.values().sum()}" +
        " = customer total ${revenueByCustomer.values().sum()}"
