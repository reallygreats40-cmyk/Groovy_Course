// Activity22_Sets.groovy
// Activity 22: Use sets for distinct values and to compare groups of ids.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Collect distinct categories, channels and customers into sets
def categories = [] as Set
def channels   = new TreeSet()          // TreeSet keeps values sorted
def customersThisWeek = [] as Set
// TODO: for each record, add f[3], f[6] and f[2] to the sets with <<


// Step 2: Print the distinct values and counts
// TODO


// Step 3: Use add() to detect a duplicate: what does it return?
// TODO: categories.add('Hardware')


// Step 4: Compare with the customers on file
def customersOnFile = ['C001', 'C002', 'C003', 'C004', 'C006'] as Set
// TODO: new customers (thisWeek - onFile), no purchases (onFile - thisWeek),
//       active and on file (intersect)


// Step 5: Check membership with 'in' for C002, C006 and C009
// TODO

