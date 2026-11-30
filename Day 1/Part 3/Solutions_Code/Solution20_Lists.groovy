// Solution20_Lists.groovy
// Activity 20: Collect values into lists and summarise them.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Build three lists: valid amounts, customer ids, transaction ids
def amounts = []
def customers = []
def ids = []
for (record in records) {
    def f = record.split(',', -1)
    def cleaned = f[4].replaceAll(/[^\d.\-]/, '')
    if (cleaned.isBigDecimal()) {
        amounts << cleaned.toBigDecimal().setScale(2, java.math.RoundingMode.HALF_UP)
    }
    customers << f[2]
    ids << f[0]
}
println "amounts  : ${amounts}"

// Step 2: Size, sum, smallest and largest
println "count ${amounts.size()}  sum ${amounts.sum()}  min ${amounts.min()}  max ${amounts.max()}"

// Step 3: A sorted copy, and the three largest amounts
println "sorted   : ${amounts.sort(false)}"
println "top 3    : ${amounts.sort(false).reverse().take(3)}"

// Step 4: Distinct customers, in first-seen order, and how many there are
def distinctCustomers = customers.unique(false)
println "customers: ${distinctCustomers}" +
        " (${distinctCustomers.size()} distinct of ${customers.size()})"

// Step 5: First and last transaction ids, and the ids from position 3 to 5
println "first ${ids.first()}, last ${ids.last()}, 3rd to 5th ${ids[2..4]}"
println "as text  : ${ids.join(', ')}"
