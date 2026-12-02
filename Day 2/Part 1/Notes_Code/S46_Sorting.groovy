// S46_Sorting.groovy
// Sorting with closures: by a key, by a comparison, and by several keys.

def orders = [[id: 'O1', region: 'North', total: 120.00],
              [id: 'O2', region: 'South', total: 15.50],
              [id: 'O3', region: 'North', total: 600.00],
              [id: 'O4', region: 'East', total: 120.00]]

// One-parameter closure: sort by the value it returns (ascending)
println orders.sort(false) { it.total }*.id                  // [O2, O1, O4, O3]

// Descending: negate a number, or reverse the result
println orders.sort(false) { -it.total }*.id                          // [O3, O1, O4, O2]

// Two-parameter closure: a comparator returning -1, 0 or 1 via <=>
// Region ascending, then total descending; ?: moves to the next key on a tie
def byRegionThenTotal = { a, b -> a.region <=> b.region ?: b.total <=> a.total }
println orders.sort(false, byRegionThenTotal)*.id             // [O4, O3, O1, O2]

// Top N, max and min by a key
println orders.sort(false) { -it.total }.take(2)*.id                  // [O3, O1]
println orders.max { it.total }.id                                    // O3
println orders.min { it.total }.id                                    // O2

// Case-insensitive sort of text
println(['delta', 'Acme', 'brightside'].sort(false) { it.toLowerCase() })

// sort(false) keeps the original order unchanged
println "original: ${orders*.id}"
