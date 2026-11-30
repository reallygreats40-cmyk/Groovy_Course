// Activity12_FormattedReport.groovy
// Activity 12: Produce an aligned text report of credit limits.

def records = new File('data/customers.csv').readLines().drop(1)

// Step 1: A centred title and a column header using String.format
// TODO: ' CREDIT LIMIT REPORT '.center(44, '=')
// TODO: String.format('%-5s %-20s %-7s %10s', 'Id', 'Customer', 'Region', 'Limit')
// TODO: a line of 44 dashes using '-' * 44


// Step 2: One formatted line per customer; limits with 2 decimal places
BigDecimal total = 0
for (record in records) {
    def f = record.split(',', -1)
    // TODO: name: trimmed, single-spaced, Title Case, at most 20 characters (take(20))
    // TODO: region: trimmed, lower case, capitalize()
    // TODO: limitText = f[6].trim()

    // Step 3: Show a dash for limits that are blank or not numbers
    // TODO: if limitText.isBigDecimal(): add to total, print with '%-5s %-20s %-7s %10.2f'
    // TODO: else print the same layout with '-' in the last column (%10s)

}

// Step 4: A total line using padRight and padLeft
// TODO: 'Total credit'.padRight(34, '.') + String.format('%10.2f', total)


// Step 5: A triple-quoted footer with stripIndent
// TODO: two lines: the source file, and what a dash means

