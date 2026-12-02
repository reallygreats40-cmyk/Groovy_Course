// S44_FindAndFilter.groovy
// Selecting elements with closures that return true or false.

def amounts = [120.00, 89.99, 15.50, 600.00, 89.99, 49.95]

println amounts.findAll { it > 50 }            // every match (4 values)
println amounts.find { it > 500 }              // first match only: 600.00
println amounts.find { it > 1000 }             // no match: null
println amounts.any { it > 500 }               // at least one? true
println amounts.every { it > 10 }              // all of them? true
println amounts.count { it < 100 }             // how many? 4
println amounts.findIndexOf { it == 600.00 }   // position of first match: 3

// grep filters by a pattern, a class, a range or a closure
def raw = ['1001', 'abc', '1007', '', '1010']
println raw.grep(~/\d{4}/)                    // regex pattern: [1001, 1007, 1010]
println([4, 'x', 2.5, null].grep(Number))     // by class: [4, 2.5]
println([5, 50, 500].grep(10..100))           // by range (integers): [50]

// Filtering records (maps) by several conditions
def orders = [[id: 'O1', region: 'North', total: 120.00, status: 'shipped'],
              [id: 'O2', region: 'South', total: 15.50, status: 'cancelled'],
              [id: 'O3', region: 'North', total: 600.00, status: 'shipped']]
def northShipped = orders.findAll { it.region == 'North' && it.status == 'shipped' }
println northShipped*.id                     // [O1, O3]
