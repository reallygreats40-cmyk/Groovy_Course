// Solution70_RuntimeErrors.groovy
// Activity 70: Seven tasks, each of which stopped with a runtime error.
// The comment in each task names the exception that was raised and the fix.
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

// Task 1: NullPointerException: the key was misspelt as 'ammount', which gives null
attempt('1 first amount') { rows[0].amount.toBigDecimal() }

// Task 2: NumberFormatException on '£120.00' and 'n/a': clean the text and skip non-numbers
attempt('2 total of amounts') {
    rows.collect { it.amount.replace('£', '') }.findAll { it.isBigDecimal() }.sum { it.toBigDecimal() }
}

// Task 3: MissingMethodException: a String has no toLocalDate(); parse it instead
attempt('3 first date') { LocalDate.parse(rows[0].date).dayOfWeek }

// Task 4: GroovyCastException: a List cannot be stored in an int; take its size
attempt('4 debit count') { int count = rows.findAll { it.type == 'debit' }.size(); count }

// Task 5: DateTimeParseException on 2026-11-31: catch it and skip the row
attempt('5 November rows') {
    rows.findAll { r ->
        try { LocalDate.parse(r.date).month.toString() == 'NOVEMBER' }
        catch (DateTimeParseException e) { false }
    }*.id
}

// Task 6: NullPointerException: find returns null for an unknown id; use ?. and ?:
attempt('6 amount of T099') { rows.find { it.id == 'T099' }?.amount ?: 'not found' }

// Task 7: ArithmeticException (non-terminating decimal) from Java's divide: give a scale
attempt('7 share of three') { new BigDecimal('100.00').divide(3, 2, RoundingMode.HALF_UP) }
