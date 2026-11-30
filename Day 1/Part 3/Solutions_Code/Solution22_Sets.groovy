// Solution22_Sets.groovy
// Activity 22: Use sets for distinct values and to compare groups of ids.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Collect distinct categories, channels and customers into sets
def categories = [] as Set
def channels   = new TreeSet()          // TreeSet keeps values sorted
def customersThisWeek = [] as Set
for (record in records) {
    def f = record.split(',', -1)
    categories << f[3]
    channels << f[6]
    customersThisWeek << f[2]
}

// Step 2: Print the distinct values and counts
println "categories (${categories.size()}): ${categories}"
println "channels   (${channels.size()}): ${channels}"

// Step 3: Use add() to detect a duplicate
println "add 'Hardware' again -> ${categories.add('Hardware')}"

// Step 4: Compare with the customers on file
def customersOnFile = ['C001', 'C002', 'C003', 'C004', 'C006'] as Set
println "new customers     : ${customersThisWeek - customersOnFile}"
println "no purchases      : ${customersOnFile - customersThisWeek}"
println "active and on file: ${customersThisWeek.intersect(customersOnFile)}"

// Step 5: Check membership with 'in'
for (c in ['C002', 'C006', 'C009']) {
    println "${c}: bought this week? ${c in customersThisWeek}, on file? ${c in customersOnFile}"
}
