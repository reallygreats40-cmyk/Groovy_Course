// Activity24_TransactionPipeline.groovy
// Activity 24: Parse, validate, aggregate and write a daily summary.
// Arguments (optional): [inputFile] [outputFolder]
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Step 1: Configuration, formatters and flag spellings
// TODO: inputFile (args[0] or 'data/transactions.csv'), outDir (args[1] or 'output')
// TODO: exit with code 1 if the input is missing
// TODO: the two DateTimeFormatters from Activity 19
// TODO: def yes = ['y', 'yes', 'true', '1'] as Set, no = ['n', 'no', 'false', '0', ''] as Set


// Step 2: Parse every line into a typed Map; keep rejects with a reason
def good = [], rejects = []
// TODO: for each data line: f = line.split(',', -1)*.trim()
// TODO: parse the date (or null), clean the amount, normalise the flag
// TODO: reason = bad date / bad amount / bad flag, or null if the row is valid
// TODO: if reason -> rejects << "id: reason"; else good << [id:, date:, customer:,
//       category:, amount: (BigDecimal, 2 dp), refunded: (true/false)]


// Step 3: Aggregate net sales (refunds excluded) by date
def byDate = new TreeMap()                        // keys kept in date order
def refunds = 0
// TODO: for each good transaction: count refunds and skip them; otherwise
//       def day = byDate[t.date] ?: [sales: 0.00, count: 0, customers: [] as Set]
//       add the amount, increase the count, add the customer; byDate[t.date] = day


// Step 4: Write the daily summary CSV
// TODO: outDir.mkdirs(); header 'date,day,transactions,customers,net_sales'
// TODO: one line per entry of byDate (use customers.size() for the customer count)


// Step 5: Report: print the CSV, rejects on System.err, and a summary line
// TODO: parsed, rejected, refunds, net sales (byDate.values()*.sales.sum())

