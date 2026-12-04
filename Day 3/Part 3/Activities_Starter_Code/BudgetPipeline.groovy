// BudgetPipeline.groovy
// Loads transactions, then reports spending by category and categories over budget.
// WARNING: this version contains THREE bugs. Activity 72 asks you to find and fix them.
import java.time.YearMonth

class BudgetPipeline {

    List<Map> transactions = []
    List<String> rejected = []

    void load(List<String> lines) {
        lines[1..-2].each { line ->                                    // skip the header
            try {
                transactions << TransactionParser.parse(line)
            } catch (IllegalArgumentException e) {
                rejected << "${line.split(',')[0]}: ${e.message}".toString()
            }
        }
    }

    Map<String, BigDecimal> spendByCategory(YearMonth month) {
        transactions.findAll { YearMonth.from(it.date) == month }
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
