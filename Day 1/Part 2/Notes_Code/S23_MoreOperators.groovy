// S23_MoreOperators.groovy
// Assignment, range, membership and string operators for data work.

def total = 0
total += 10.00                       // total = total + 10.00
total -= 2.50
total *= 2
println "total = ${total}"

def count = 0
count++                              // add one (same as count += 1)
println "count = ${count}"

// Ranges: 1..5 includes 5, 1..<5 stops before 5
println ((1..5).size())              // 5
println ((1..<5).size())             // 4

// 'in' tests membership in a list or range
def region = 'East'
println region in ['North', 'South', 'East', 'West']     // true
def month = 13
println month in 1..12                                    // false
println 2500.00 in 1000..<3000       // false: an integer range holds only Integers
println 2500.00 >= 1000 && 2500.00 < 3000                 // true: compare instead

// String operators
println '-' * 20                     // repeat
println 'order_1006.csv' - '.csv'    // remove first occurrence
println 'North' + ' ' + 'region'     // concatenate
