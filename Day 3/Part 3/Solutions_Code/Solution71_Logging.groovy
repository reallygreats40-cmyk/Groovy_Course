// Solution71_Logging.groovy
// Activity 71: Use logging to find out why StatementLoader reported too little spending.
import java.util.logging.Level
import java.util.logging.LogRecord
import java.util.logging.Logger
import java.util.logging.SimpleFormatter
import java.util.logging.StreamHandler

// Step 3: one short line per message, written to the Console
System.setProperty('java.util.logging.SimpleFormatter.format', '%4$-7s %5$s%n')
def root = Logger.getLogger('')
root.handlers.each { root.removeHandler(it) }
def handler = new StreamHandler(System.out, new SimpleFormatter()) {
    void publish(LogRecord r) { super.publish(r); flush() }
}
handler.level = Level.ALL
root.addHandler(handler)

def lines = new File('data/transactions.csv').readLines()

// Step 4: run at INFO (summary and warnings only), then at FINE (every decision)
Logger.getLogger('StatementLoader').level = Level.INFO
def debits = new StatementLoader().loadDebits(lines)
println '--- FINE'
Logger.getLogger('StatementLoader').level = Level.FINE
new StatementLoader().loadDebits(lines)

// Step 5: after the fixes, T003 ('Debit') and T004 ('£120.00') are included
println "debit ids: ${debits*.id}"
println "total spending: ${debits.sum { it.amount }}"
