// Solution65_DataChecks.groovy
// Activity 65: Check the transactions file with assertions before it is used.

// Step 1: Load the file into maps (all values are still text)
def lines = new File('data/transactions.csv').readLines()
def header = lines[0].split(',') as List
def rows = lines.drop(1).collect { [header, it.split(',', -1) as List].transpose().collectEntries() }
println "${rows.size()} rows, columns ${header}"

// Step 2: A power assert on something that must be true
assert header == ['id', 'date', 'account', 'type', 'amount', 'currency', 'category']
assert rows.every { it.size() == 7 }

// A helper: true when the text is a real ISO date
boolean realDate(String text) {
    try { java.time.LocalDate.parse(text); true } catch (java.time.format.DateTimeParseException e) { false }
}

// Step 3: Named checks, each a closure returning true or false
def checks = [
    'ids are unique'                  : { rows*.id.unique().size() == rows.size() },
    'every amount is a number'        : { rows.every { it.amount.replace('£', '').isBigDecimal() } },
    'type is credit or debit'         : { rows.every { it.type in ['credit', 'debit'] } },
    'currency is upper-case GBP / EUR': { rows.every { it.currency in ['GBP', 'EUR'] } },
    'every date is a real date'       : { rows.every { realDate(it.date) } },
    'every row has a category'        : { rows.every { it.category } }
]

// Step 4: Run all checks and list the rows that break each failed rule
def offenders = [
    'ids are unique'                  : { rows.countBy { it.id }.findAll { it.value > 1 }.keySet() },
    'every amount is a number'        : { rows.findAll { !it.amount.replace('£', '').isBigDecimal() }*.id },
    'type is credit or debit'         : { rows.findAll { !(it.type in ['credit', 'debit']) }*.id },
    'currency is upper-case GBP / EUR': { rows.findAll { !(it.currency in ['GBP', 'EUR']) }*.id },
    'every date is a real date'       : { rows.findAll { !realDate(it.date) }*.id },
    'every row has a category'        : { rows.findAll { !it.category }*.id }
]
checks.each { name, check ->
    def ok = check()
    println "${ok ? 'PASS' : 'FAIL'}  ${name.padRight(33)} ${ok ? '' : offenders[name]()}"
}

// Step 5: Show the power assert message for one failed rule
try {
    assert rows.findAll { it.type == 'Debit' }.isEmpty() : 'types must be lower case'
} catch (AssertionError e) {
    println "assertion message: ${e.message.readLines()[0]}"
}
println "${checks.count { n, c -> !c() }} of ${checks.size()} checks failed"
