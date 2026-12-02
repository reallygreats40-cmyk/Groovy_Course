// S45_Transform.groovy
// Transforming every element: collect, collectEntries, sum and inject.

def orders = [[id: 'O1', qty: 4, price: 2.50],
              [id: 'O2', qty: 1, price: 19.99],
              [id: 'O3', qty: 10, price: 2.50]]

// collect: one result per element, in a new list
def totals = orders.collect { it.qty * it.price }
println totals                                          // [10.00, 19.99, 25.00]

// collect can build new maps: add a field without changing the originals
def withTotal = orders.collect { it + [total: it.qty * it.price] }
println withTotal[0]

// collectEntries: build a map (here a lookup from id to total)
def totalById = orders.collectEntries { [(it.id): it.qty * it.price] }
println totalById                              // [O1:10.00, O2:19.99, O3:25.00]

// sum with a closure, and inject for any running calculation
println orders.sum { it.qty * it.price }                // 54.99
println orders.inject(0) { acc, o -> acc + o.qty }      // total quantity: 15

// collectMany flattens lists returned for each element
def lines = ['Widget,Gadget', 'Licence']
println lines.collectMany { it.split(',') as List }     // [Widget, Gadget, Licence]

// withIndex pairs each element with its position
println(['North', 'South'].withIndex().collect { r, i -> "${i + 1}:${r}" })
