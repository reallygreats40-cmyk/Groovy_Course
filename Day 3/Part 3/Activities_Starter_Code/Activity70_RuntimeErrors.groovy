// Activity70_RuntimeErrors.groovy
// Activity 70: Seven tasks, each of which stops with a runtime error.
// Step 1: Run the script. For each task note the exception type and message.
// Step 2: Decide what kind of mistake each exception points to (see the notes, S101).
// Step 3: Fix each task so that it prints OK and a sensible result; do not just catch
//         the exception and hide it.
// Step 4: Write a comment in each task naming the exception and the fix.
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeParseException

def lines = new File('data/transactions.csv').readLines()
def header = lines[0].split(',') as List
def rows = lines.drop(1).collect { [header, it.split(',', -1) as List].transpose().collectEntries() }

// Runs one task, printing its result or the exception it raised
def attempt = { String label, Closure task ->
    try { println "${label.padRight(20)} OK     ${task()}" }
    catch (Throwable e) {
        def msg = e.message?.readLines()?.getAt(0) ?: ''
        if (msg.size() > 80) msg = msg.take(80) + ' ...'
        println "${label.padRight(20)} ERROR  ${e.getClass().simpleName}: ${msg}"
    }
}

// Task 1: the amount of the first row as a BigDecimal
attempt('1 first amount') { rows[0].ammount.toBigDecimal() }

// Task 2: the total of all amounts that are numbers ('£120.00' counts as 120.00)
attempt('2 total of amounts') { rows.sum { it.amount.toBigDecimal() } }

// Task 3: the day of the week of the first row's date
attempt('3 first date') { rows[0].date.toLocalDate().dayOfWeek }

// Task 4: the number of rows whose type is 'debit', stored in an int
attempt('4 debit count') { int count = rows.findAll { it.type == 'debit' }; count }

// Task 5: the ids of rows dated in November (skip rows whose date is not a real date)
attempt('5 November rows') { rows.findAll { LocalDate.parse(it.date).month.toString() == 'NOVEMBER' }*.id }

// Task 6: the amount of transaction T099, or 'not found'
attempt('6 amount of T099') { rows.find { it.id == 'T099' }.amount }

// Task 7: 100.00 shared three ways, to 2 decimal places, using Java's BigDecimal.divide
attempt('7 share of three') { new BigDecimal('100.00').divide(3) }
