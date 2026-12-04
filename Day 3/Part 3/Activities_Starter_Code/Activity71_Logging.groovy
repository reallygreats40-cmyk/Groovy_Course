// Activity71_Logging.groovy
// Activity 71: StatementLoader reports too little spending. Add logging to find out why.
import java.util.logging.Level
import java.util.logging.LogRecord
import java.util.logging.Logger
import java.util.logging.SimpleFormatter
import java.util.logging.StreamHandler

// Step 1: In StatementLoader.groovy add @Log (import groovy.util.logging.Log) to the class.
// Step 2: In loadDebits log: INFO the number of lines read; FINE each line that is not a debit
//         (with its type); FINE each debit loaded; WARNING each amount that is not a number
//         (instead of ignoring it); INFO the number of debits and their total at the end.
// Step 3: Here, configure logging: format '%4$-7s %5$s%n' (system property
//         java.util.logging.SimpleFormatter.format), remove the root logger's handlers, and add
//         a StreamHandler on System.out whose publish() also calls flush(); level ALL
// TODO

def lines = new File('data/transactions.csv').readLines()

// Step 4: Set Logger.getLogger('StatementLoader').level to INFO and run the loader;
//         then set it to FINE and run it again. Which ids are missing, and why?
def debits = new StatementLoader().loadDebits(lines)
// TODO

// Step 5: Fix the two problems in StatementLoader (type written as 'Debit', amount with '£'),
//         run again, and compare the totals
println "debit ids: ${debits*.id}"
println "total spending: ${debits.sum { it.amount }}"
