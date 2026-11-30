// S33_Lists.groovy
// A List is an ordered collection that allows duplicates.

def amounts = [120.00, 89.99, 15.50, 600.00, 89.99]
println "amounts : ${amounts}  size ${amounts.size()}"
println "first ${amounts[0]}, last ${amounts[-1]}, 2nd-3rd ${amounts[1..2]}"

amounts << 49.95                       // append (same as add)
amounts.add(0, 300.00)                 // insert at index 0
amounts.remove(amounts.size() - 1)     // remove by index
println "changed : ${amounts}"

// Summary methods
println "sum ${amounts.sum()}  min ${amounts.min()}  max ${amounts.max()}"
println "contains 600? ${amounts.contains(600.00)}  index of 89.99: ${amounts.indexOf(89.99)}"

// Sorting: sort() CHANGES the list; sort(false) returns a sorted copy
def sorted = amounts.sort(false)
println "sorted copy: ${sorted}"
println "original   : ${amounts}"
println "top 3      : ${amounts.sort(false).reverse().take(3)}"

// Duplicates and joining
println "distinct   : ${amounts.unique(false)}"
println "as text    : ${amounts.join(' | ')}"
