// Solution12_FormattedReport.groovy
// Activity 12: Produce an aligned text report of credit limits.

def records = new File('data/customers.csv').readLines().drop(1)

// Step 1: A centred title and a column header using String.format
println ' CREDIT LIMIT REPORT '.center(44, '=')
println String.format('%-5s %-20s %-7s %10s', 'Id', 'Customer', 'Region', 'Limit')
println '-' * 44

// Step 2: One formatted line per customer; limits with 2 decimal places
BigDecimal total = 0
for (record in records) {
    def f = record.split(',', -1)
    def name   = f[1].trim().toLowerCase().tokenize(' ')*.capitalize().join(' ').take(20)
    def region = f[5].trim().toLowerCase().capitalize()
    def limitText = f[6].trim()
    // Step 3: Show a dash for limits that are blank or not numbers
    if (limitText.isBigDecimal()) {
        def limit = limitText.toBigDecimal()
        total += limit
        println String.format('%-5s %-20s %-7s %10.2f', f[0], name, region, limit)
    } else {
        println String.format('%-5s %-20s %-7s %10s', f[0], name, region, '-')
    }
}

// Step 4: A total line using padRight and padLeft
println '-' * 44
println 'Total credit'.padRight(34, '.') + String.format('%10.2f', total)

// Step 5: A triple-quoted footer with stripIndent
println '''\
    Source: data/customers.csv
    A dash (-) means the limit is blank or not a number.'''.stripIndent()
