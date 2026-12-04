// Solution68_FeeCalculatorTest.groovy
// Activity 68: The tests that exposed three bugs in FeeCalculator, plus boundary tests.
import org.junit.Test
import static org.junit.Assert.*

class Solution68_FeeCalculatorTest {

    static Map debit(BigDecimal amount, String currency = 'GBP') {
        [type: 'debit', amount: amount, currency: currency]
    }
    static Map credit(BigDecimal amount) { [type: 'credit', amount: amount, currency: 'GBP'] }

    // Given tests (these failed before the fixes)
    @Test void creditIsFree()                 { assertEquals(0.00, FeeCalculator.fee(credit(2500.00))) }
    @Test void smallDebitPaysMinimumFee()     { assertEquals(0.30, FeeCalculator.fee(debit(20.00))) }
    @Test void ordinaryDebitPaysHalfPercent() { assertEquals(0.60, FeeCalculator.fee(debit(120.00))) }
    @Test void largeDebitIsCapped()           { assertEquals(5.00, FeeCalculator.fee(debit(2000.00))) }
    @Test void foreignDebitPaysExtra()        { assertEquals(1.40, FeeCalculator.fee(debit(80.00, 'EUR'))) }

    // Step 5: boundary tests added after the fix
    @Test void exactlyAtMinimum()             { assertEquals(0.30, FeeCalculator.fee(debit(60.00))) }
    @Test void justAboveMinimum()             { assertEquals(0.31, FeeCalculator.fee(debit(61.00))) }
    @Test void exactlyAtMaximum()             { assertEquals(5.00, FeeCalculator.fee(debit(1000.00))) }
    @Test void halfPennyRoundsUp()            { assertEquals(0.33, FeeCalculator.fee(debit(65.00))) }
    @Test void foreignAndCappedTogether()     { assertEquals(6.00, FeeCalculator.fee(debit(5000.00, 'EUR'))) }
}
