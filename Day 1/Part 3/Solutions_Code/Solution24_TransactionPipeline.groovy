// Solution24_TransactionPipeline.groovy
// Activity 24: Parse, validate, aggregate and write a daily summary.
// Arguments (optional): [inputFile] [outputFolder]
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Step 1: Configuration, formatters and flag spellings
def inputFile = new File(args.length > 0 ? args[0] : 'data/transactions.csv')
def outDir    = new File(args.length > 1 ? args[1] : 'output')
if (!inputFile.exists()) {
    System.err.println "ERROR: ${inputFile} not found"
    System.exit(1)
}
def uk   = DateTimeFormatter.ofPattern('dd/MM/yyyy')
def text = DateTimeFormatter.ofPattern('d MMM yyyy', Locale.UK)
def yes = ['y', 'yes', 'true', '1'] as Set, no = ['n', 'no', 'false', '0', ''] as Set

// Step 2: Parse every line into a typed Map; keep rejects with a reason
def good = [], rejects = []
for (line in inputFile.readLines().drop(1)) {
    def f = line.split(',', -1)*.trim()
    def d = f[1]
    LocalDate date = d ==~ /\d{4}-\d{2}-\d{2}/          ? LocalDate.parse(d)       :
                     d ==~ /\d{2}\/\d{2}\/\d{4}/         ? LocalDate.parse(d, uk)   :
                     d ==~ /\d{1,2} [A-Z][a-z]{2} \d{4}/ ? LocalDate.parse(d, text) : null
    def amountText = f[4].replaceAll(/[^\d.\-]/, '')
    def flag = f[5].toLowerCase()
    def reason = !date                        ? "bad date '${d}'"      :
                 !amountText.isBigDecimal()   ? "bad amount '${f[4]}'" :
                 !(flag in yes || flag in no) ? "bad flag '${f[5]}'"   : null
    if (reason) { rejects << "${f[0]}: ${reason}"; continue }
    def amount = amountText.toBigDecimal().setScale(2, java.math.RoundingMode.HALF_UP)
    good << [id: f[0], date: date, customer: f[2], category: f[3],
             amount: amount, refunded: flag in yes]
}

// Step 3: Aggregate net sales (refunds excluded) by date, with a Set of customers
def byDate = new TreeMap()                        // keys kept in date order
def refunds = 0
for (t in good) {
    if (t.refunded) { refunds++; continue }
    def day = byDate[t.date] ?: [sales: 0.00, count: 0, customers: [] as Set]
    day.sales += t.amount
    day.count++
    day.customers << t.customer
    byDate[t.date] = day
}

// Step 4: Write the daily summary CSV
outDir.mkdirs()
def out = new File(outDir, 'daily_summary.csv')
def sb = new StringBuilder('date,day,transactions,customers,net_sales\n')
for (e in byDate) {
    sb << "${e.key},${e.key.dayOfWeek.toString().take(3)},${e.value.count}," +
          "${e.value.customers.size()},${e.value.sales}\n"
}
out.text = sb.toString()

// Step 5: Report
print sb
for (r in rejects) System.err.println "REJECT ${r}"
println "Parsed ${good.size()}, rejected ${rejects.size()}, " +
        "refunds ${refunds}, net sales ${byDate.values()*.sales.sum()}"
println "Wrote ${out.path}"
