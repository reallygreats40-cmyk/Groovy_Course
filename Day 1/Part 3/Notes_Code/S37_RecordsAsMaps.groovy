// S37_RecordsAsMaps.groovy
// Read a CSV file into a List of Maps, so columns are used by NAME.

def lines  = new File('data/sales.csv').readLines()
def header = lines[0].split(',')
def records = []                                  // will hold one Map per row

for (line in lines.drop(1)) {
    def values = line.split(',', -1)
    def row = [:]                                 // empty LinkedHashMap
    for (i in 0..<header.size()) row[header[i]] = values[i]
    records << row
}

println "first record: ${records[0]}"
println "region of 3rd: ${records[2].region}"

// Filter and total with a plain loop, using column names
def northTotal = 0.00
for (r in records) {
    if (r.region == 'North' && r.quantity) {
        northTotal += r.quantity.toInteger() * r.unit_price.toBigDecimal()
    }
}
println "North revenue: ${northTotal}"
