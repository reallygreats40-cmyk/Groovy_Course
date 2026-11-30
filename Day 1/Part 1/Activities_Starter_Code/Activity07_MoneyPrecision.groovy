// Activity07_MoneyPrecision.groovy
// Activity 7: Compare exact (BigDecimal) and approximate (double) money totals.

// Step 1: Unit prices (as read from a file) and quantities for six order lines
def prices     = ['0.10', '0.20', '0.70', '2.50', '19.99', '7.25']
def quantities = [1, 1, 1, 4, 1, 3]

// Step 2: Accumulate the revenue twice: with BigDecimal and with double
BigDecimal exactTotal = 0
double approxTotal = 0
// TODO: for (i in 0..<prices.size()) { ... }
// TODO: exactTotal  += prices[i].toBigDecimal() * quantities[i]
// TODO: approxTotal += prices[i].toDouble() * quantities[i]


// Step 3: Print both totals and the difference
// TODO


// Step 4: Calculate VAT at 20% and round to 2 decimal places (HALF_UP)
// TODO: (exactTotal * 0.20).setScale(2, java.math.RoundingMode.HALF_UP)
// TODO: print the VAT and the gross total


// Step 5: Average line value, then split the total into pounds and pence
// TODO: average = (exactTotal / prices.size()) rounded to 2 places
// TODO: int totalPence = (exactTotal * 100).toInteger()
// TODO: pounds = totalPence.intdiv(100), pence = totalPence % 100

