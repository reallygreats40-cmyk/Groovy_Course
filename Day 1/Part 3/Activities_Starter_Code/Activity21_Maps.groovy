// Activity21_Maps.groovy
// Activity 21: Use maps for records and for lookups.

def lines  = new File('data/transactions.csv').readLines()
def header = lines[0].split(',')

// Step 1: A lookup map from customer id to customer name
// TODO: [C001: 'Acme Ltd', C002: 'Brightside Co', C003: 'Corner Shop', C004: 'Delta Foods']


// Step 2: Turn each line into a Map keyed by the column names
def records = []
// TODO: for each line: values = line.split(',', -1); row = [:]
// TODO: for (i in 0..<header.size()) row[header[i]] = values[i].trim()
// TODO: records << row; then print records[0]


// Step 3: Add a customer_name key to every record using the lookup map,
//         with "Unknown (<id>)" for customers that are not in it
// TODO: r.customer_name = customerNames[r.customer_id] ?: ...


// Step 4: Read values by column name: print id, name, category and channel
//         for the first four records, then the last record
// TODO


// Step 5: Print the keys of a record, and check for a 'region' key
// TODO: keySet(), containsKey('region'), and the value of r.region

