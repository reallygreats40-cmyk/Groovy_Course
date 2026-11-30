// S34_Maps.groovy
// A Map stores values by key: ideal for records and lookups.

def txn = [id: 'T001', customer: 'C001', amount: 1250.00, refunded: false]
println txn
println "id ${txn.id}, amount ${txn['amount']}, class ${txn.getClass().simpleName}"

txn.channel = 'online'                 // add or update a key
txn['amount'] = 1200.00
txn.remove('refunded')
println "updated: ${txn}"
println "keys: ${txn.keySet()}  values: ${txn.values()}"

// Missing keys return null; supply defaults
println "region: ${txn.region}"                          // null
println "region: ${txn.region ?: 'Unknown'}"            // Elvis default
println "region: ${txn.getOrDefault('region', 'n/a')}"  // only if key absent
println "has key 'channel'? ${txn.containsKey('channel')}"

// A lookup table: customer id -> name
def customers = [C001: 'Acme Ltd', C002: 'Brightside Co']
for (id in ['C001', 'C002', 'C009']) {
    println "${id} -> ${customers[id] ?: 'unknown customer'}"
}

// Pitfall: keys are taken literally; use (parentheses) for a variable key
def col = 'region'
println "${[col: 'North']}  vs  ${[(col): 'North']}"
