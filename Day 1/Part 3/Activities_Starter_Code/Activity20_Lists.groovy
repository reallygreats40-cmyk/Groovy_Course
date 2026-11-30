// Activity20_Lists.groovy
// Activity 20: Collect values into lists and summarise them.

def records = new File('data/transactions.csv').readLines().drop(1)

// Step 1: Build three lists: valid amounts, customer ids, transaction ids
def amounts = []
def customers = []
def ids = []
// TODO: loop over records; clean the amount as in Activity 17 and append it
//       with << when valid (2 decimal places); append f[2] and f[0] to the other lists
// TODO: print amounts


// Step 2: Size, sum, smallest and largest
// TODO: amounts.size(), sum(), min(), max()


// Step 3: A sorted copy, and the three largest amounts
// TODO: amounts.sort(false)  and  amounts.sort(false).reverse().take(3)


// Step 4: Distinct customers, in first-seen order, and how many there are
// TODO: customers.unique(false)


// Step 5: First and last transaction ids, and the ids from position 3 to 5
// TODO: ids.first(), ids.last(), ids[2..4], ids.join(', ')

