// Solution21_Maps.groovy
// Activity 21: Use maps for records and for lookups.

def lines  = new File('data/transactions.csv').readLines()
def header = lines[0].split(',')

// Step 1: A lookup map from customer id to customer name
def customerNames = [C001: 'Acme Ltd', C002: 'Brightside Co',
                     C003: 'Corner Shop', C004: 'Delta Foods']

// Step 2: Turn each line into a Map keyed by the column names
def records = []
for (line in lines.drop(1)) {
    def values = line.split(',', -1)
    def row = [:]
    for (i in 0..<header.size()) row[header[i]] = values[i].trim()
    records << row
}
println "first record: ${records[0]}"

// Step 3: Add a new key to every record using the lookup map,
//         with a default for unknown customers
for (r in records) {
    r.customer_name = customerNames[r.customer_id] ?: "Unknown (${r.customer_id})"
}

// Step 4: Read values by column name
for (r in records.take(4)) {
    println "${r.txn_id} ${r.customer_name.padRight(15)} ${r.category.padRight(9)} ${r.channel}"
}
println "last: ${records[-1].txn_id} ${records[-1].customer_name}"

// Step 5: Inspect the keys and check for a key that does not exist
println "columns now: ${records[0].keySet()}"
println "has 'region' column? ${records[0].containsKey('region')}, value: ${records[0].region}"
