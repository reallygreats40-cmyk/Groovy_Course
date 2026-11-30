// Solution06_ValueClassifier.groovy
// Activity 6: Classify raw values so that bad data can be found early.

def records = new File('data/orders.csv').readLines().drop(1)

// Step 1: Counters for the quantity column
def integers = 0, decimals = 0, blanks = 0, texts = 0

// Step 2: Classify each quantity value with isInteger / isBigDecimal / isEmpty
for (record in records) {
    def qty = record.split(',', -1)[4].trim()
    if (qty.isInteger())         integers++
    else if (qty.isBigDecimal()) decimals++
    else if (qty.isEmpty())      blanks++
    else {
        texts++
        System.err.println "Not a number in quantity: '${qty}'"
    }
}
println "quantity -> integer:${integers} decimal:${decimals} blank:${blanks} text:${texts}"

// Step 3: Check the order_date column: yyyy-MM-dd with month 1-12, day 1-31
def validDates = 0
for (record in records) {
    def date  = record.split(',', -1)[1]
    def parts = date.split('-')
    def ok = parts.length == 3 &&
             parts[0].isInteger() && parts[1].isInteger() && parts[2].isInteger() &&
             parts[1].toInteger() in 1..12 && parts[2].toInteger() in 1..31
    if (ok) validDates++ else System.err.println "Invalid order_date: '${date}'"
}

// Step 4: Print the date summary
println "order_date -> valid:${validDates} invalid:${records.size() - validDates}"
