// Activity23_Aggregation.groovy
// Activity 23: Iterate over records and aggregate totals with maps.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Empty maps for the totals and counts
def revenueByCategory = [:]
def countByChannel    = [:]
def revenueByCustomer = [:]

// Step 2: One pass over the records, skipping invalid amounts and refunds
//         (refunded = f[5] in ['y', 'yes', 'true', '1'] after trim/lower case)
// TODO: for (record in records) { ... continue when invalid or refunded ... }

    // Step 3: Accumulate with the "existing value or 0" pattern
    // TODO: revenueByCategory[f[3]] = (revenueByCategory[f[3]] ?: 0) + amount
    // TODO: the same idea for countByChannel (+ 1) and revenueByCustomer


// Step 4: Print each map, iterating over its entries in key order
// TODO: for (e in revenueByCategory.sort()) println "${e.key} ${e.value}"


// Step 5: Find the customer with the highest revenue using a loop, then
//         check that the category total equals the customer total
// TODO

