// Activity68_FeeCalculatorTest.groovy
// Activity 68: These tests describe the fee rules. Run them: most fail, because
// FeeCalculator.groovy contains three bugs. Use the failures to find and fix the bugs.
import org.junit.Test
import static org.junit.Assert.*

class Activity68_FeeCalculatorTest {

    static Map debit(BigDecimal amount, String currency = 'GBP') {
        [type: 'debit', amount: amount, currency: currency]
    }
    static Map credit(BigDecimal amount) { [type: 'credit', amount: amount, currency: 'GBP'] }

    @Test void creditIsFree()                 { assertEquals(0.00, FeeCalculator.fee(credit(2500.00))) }
    @Test void smallDebitPaysMinimumFee()     { assertEquals(0.30, FeeCalculator.fee(debit(20.00))) }
    @Test void ordinaryDebitPaysHalfPercent() { assertEquals(0.60, FeeCalculator.fee(debit(120.00))) }
    @Test void largeDebitIsCapped()           { assertEquals(5.00, FeeCalculator.fee(debit(2000.00))) }
    @Test void foreignDebitPaysExtra()        { assertEquals(1.40, FeeCalculator.fee(debit(80.00, 'EUR'))) }

    // Step 5: after fixing the bugs, add boundary tests: exactly 0.30 (60.00), just above
    //         (61.00 -> 0.31), exactly 5.00 (1000.00), half a penny (65.00 -> 0.33),
    //         and foreign + capped together (5000.00 EUR -> 6.00)
    // TODO
}
