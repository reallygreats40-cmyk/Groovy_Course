// Activity72_BudgetPipelineTest.groovy
// Activity 72: These tests describe what BudgetPipeline should do. Several fail,
// because BudgetPipeline.groovy contains three bugs. Do NOT change these tests:
// find and fix the bugs (use the debugger, println/inspect or logging), until all pass.
import org.junit.Before
import org.junit.Test
import java.time.YearMonth
import static org.junit.Assert.*

class Activity72_BudgetPipelineTest {

    static final YearMonth OCT = YearMonth.of(2026, 10)
    static final YearMonth NOV = YearMonth.of(2026, 11)
    BudgetPipeline pipeline

    @Before
    void loadData() {
        pipeline = new BudgetPipeline()
        pipeline.load(new File('data/transactions.csv').readLines())
    }

    @Test
    void validLinesAreLoadedAndInvalidOnesRejected() {
        assertEquals(9, pipeline.transactions.size())
        assertEquals(['T005', 'T007', 'T009', 'T010'], pipeline.rejected.collect { it.split(':')[0] })
    }

    @Test
    void lastLineIsNotLost() {
        assert pipeline.transactions*.id.contains('T013')
    }

    @Test
    void duplicateIdsAreRemoved() {
        assertEquals(1, pipeline.transactions.count { it.id == 'T002' })
    }

    @Test
    void spendingCountsDebitsOnly() {
        assertEquals([Entertainment: 12.99, Food: 45.20, Travel: 200.00], pipeline.spendByCategory(OCT))
        assertEquals([Entertainment: 38.50, Equipment: 1000.00, Food: 64.80], pipeline.spendByCategory(NOV))
    }

    @Test
    void overBudgetShowsTheExcess() {
        def budgets = [Food: 50.00, Entertainment: 30.00, Travel: 150.00, Equipment: 500.00]
        assertEquals([Entertainment: 8.50, Equipment: 500.00, Food: 14.80], pipeline.overBudget(budgets, NOV))
    }

    @Test
    void netIsCreditsMinusDebits() {
        assertEquals(2241.81, pipeline.net(OCT))
    }
}
