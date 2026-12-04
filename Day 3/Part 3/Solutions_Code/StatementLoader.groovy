// StatementLoader.groovy (corrected version, with logging)
// Loads debit transactions. Logging shows every line that is skipped and why.
import groovy.util.logging.Log

@Log
class StatementLoader {

    List<Map> loadDebits(List<String> lines) {
        log.info "reading ${lines.size() - 1} lines"
        def debits = []
        lines.drop(1).each { line ->
            def f = line.split(',', -1)
            def type = f[3].trim().toLowerCase()                       // FIX 2: 'Debit' is a debit too
            if (type != 'debit') {
                log.fine "${f[0]}: type '${f[3]}', not a debit"
                return
            }
            try {
                def amount = f[4].replaceAll(/[£,]/, '').toBigDecimal() // FIX 1: remove the £ sign
                debits << [id: f[0], amount: amount, category: f[6]]
                log.fine "${f[0]}: debit ${amount}"
            } catch (NumberFormatException e) {
                log.warning "${f[0]}: amount '${f[4]}' is not a number, skipped"   // no longer silent
            }
        }
        log.info "loaded ${debits.size()} debits, total ${debits.sum(0.00) { it.amount }}"
        debits
    }
}
