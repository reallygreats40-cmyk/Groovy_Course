// S55_DecisionTable.groovy
// Rules as DATA: an ordered list of conditions and outcomes.
// The first rule whose condition is true wins, so order matters.

def shippingRules = [
    [name: 'free over 200', band: 'FREE',     cost: 0.00,  when: { o -> o.total >= 200 }],
    [name: 'heavy, remote', band: 'FREIGHT',  cost: 45.00,
                            when: { o -> o.weight > 20 && o.region == 'Highlands' }],
    [name: 'heavy',         band: 'HEAVY',    cost: 25.00, when: { o -> o.weight > 20 }],
    [name: 'remote',        band: 'REMOTE',   cost: 12.50, when: { o -> o.region == 'Highlands' }],
    [name: 'default',       band: 'STANDARD', cost: 4.99,  when: { o -> true }]
]

def orders = [[id: 'O1', total: 250.00, weight: 30, region: 'Highlands'],
              [id: 'O2', total: 80.00,  weight: 25, region: 'Highlands'],
              [id: 'O3', total: 80.00,  weight: 25, region: 'London'],
              [id: 'O4', total: 40.00,  weight: 2,  region: 'Highlands'],
              [id: 'O5', total: 40.00,  weight: 2,  region: 'London']]

for (o in orders) {
    def rule = shippingRules.find { it.when(o) }            // first matching rule
    println "${o.id}: ${rule.band.padRight(8)} ${rule.cost.toString().padLeft(5)}  (rule: ${rule.name})"
}
// Adding or reordering a rule changes one line of the table, not nested ifs.
