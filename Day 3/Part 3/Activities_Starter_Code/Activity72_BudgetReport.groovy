// Activity72_BudgetReport.groovy
// Activity 72: Run this report before and after fixing BudgetPipeline, and compare.
import java.time.YearMonth

def pipeline = new BudgetPipeline()
pipeline.load(new File('data/transactions.csv').readLines())
def budgets = [Food: 50.00, Entertainment: 30.00, Travel: 150.00, Equipment: 500.00]

println "loaded ${pipeline.transactions.size()} transactions; rejected ${pipeline.rejected.size()}:"
pipeline.rejected.each { println "  ${it}" }
[YearMonth.of(2026, 10), YearMonth.of(2026, 11)].each { m ->
    println "${m}: spend ${pipeline.spendByCategory(m)}"
    println "         over budget ${pipeline.overBudget(budgets, m)}, net ${pipeline.net(m)}"
}
