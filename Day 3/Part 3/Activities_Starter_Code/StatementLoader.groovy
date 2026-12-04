// StatementLoader.groovy
// Loads debit transactions. It reports too little spending, and gives no clue why.
// Activity 71 asks you to add logging, use it to find two problems, and fix them.
class StatementLoader {

    List<Map> loadDebits(List<String> lines) {
        def debits = []
        lines.drop(1).each { line ->
            def f = line.split(',', -1)
            if (f[3] != 'debit') return
            try {
                debits << [id: f[0], amount: f[4].toBigDecimal(), category: f[6]]
            } catch (NumberFormatException e) {
                // bad amounts are ignored
            }
        }
        debits
    }
}
