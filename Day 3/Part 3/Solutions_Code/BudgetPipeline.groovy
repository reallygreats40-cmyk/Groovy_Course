// BudgetPipeline.groovy (corrected version)
// Loads transactions, then reports spending by category and categories over budget.
import java.time.YearMonth

class BudgetPipeline {

    List<Map> transactions = []
    List<String> rejected = []

    void load(List<String> lines) {
        lines.drop(1).each { line ->                                   // FIX 1: keep the last line
            try {
                transactions << TransactionParser.parse(line)
            } catch (IllegalArgumentException e) {
                rejected << "${line.split(',')[0]}: ${e.message}".toString()
            }
        }
        transactions = transactions.unique { it.id }                   // FIX 2: remove duplicate ids
    }

    Map<String, BigDecimal> spendByCategory(YearMonth month) {
        transactions.findAll { it.type == 'debit' && YearMonth.from(it.date) == month }   // FIX 3: debits only
                    .groupBy { it.category }
                    .collectEntries { cat, ts -> [cat, ts.sum { it.amount }] }
                    .sort()
    }

    Map<String, BigDecimal> overBudget(Map<String, BigDecimal> budgets, YearMonth month) {
        spendByCategory(month).findAll { cat, spent -> budgets.containsKey(cat) && spent > budgets[cat] }
                              .collectEntries { cat, spent -> [cat, spent - budgets[cat]] }
    }

    BigDecimal net(YearMonth month) {
        def inMonth = transactions.findAll { YearMonth.from(it.date) == month }
        inMonth.findAll { it.type == 'credit' }.sum(0.00) { it.amount } -
                inMonth.findAll { it.type == 'debit' }.sum(0.00) { it.amount }
    }
}
