// S47_Grouping.groovy
// Grouping and counting: groupBy, countBy, split, and per-group totals.

def orders = [
    [id: 'O1', region: 'North', category: 'Hardware', total: 120.00, status: 'shipped'],
    [id: 'O2', region: 'South', category: 'Software', total: 15.50, status: 'cancelled'],
    [id: 'O3', region: 'North', category: 'Software', total: 600.00, status: 'shipped'],
    [id: 'O4', region: 'East', category: 'Hardware', total: 120.00, status: 'pending'],
    [id: 'O5', region: 'North', category: 'Hardware', total: 49.95, status: 'shipped']]

// groupBy: a map from each key to the list of elements with that key
def byRegion = orders.groupBy { it.region }
println byRegion.collectEntries { region, list -> [region, list*.id] }

// countBy: how many elements per key
println orders.countBy { it.status }                // [shipped:3, cancelled:1, pending:1]

// Totals per group: group, then sum each group's list
def revenueByRegion = byRegion.collectEntries { region, list ->
    [region, list.sum { it.total }]
}
println revenueByRegion                     // [North:769.95, South:15.50, East:120.00]

// Two levels: region, then category
def nested = orders.groupBy({ it.region }, { it.category })
println nested.North.collectEntries { cat, list -> [cat, list.size()] }

// split: two lists, matching and not matching
def (shipped, other) = orders.split { it.status == 'shipped' }
println "shipped ${shipped*.id}, other ${other*.id}"

// unique by a key (keeps the first of each)
println orders.unique(false) { it.category }*.id                // [O1, O2]
