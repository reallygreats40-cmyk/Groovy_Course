// S98_TestFailuresTest.groovy
// DELIBERATELY FAILING tests, to show what JUnit reports. Read each message:
// it says what was expected, what was produced, and where.
import org.junit.Test
import static org.junit.Assert.*

class S98_TestFailuresTest {

    @Test
    void passes() {
        assertEquals('Leeds', DataCleaner.normaliseName('leeds'))
    }

    @Test
    void wrongExpectation() {                       // fails: the test's expectation is wrong
        assertEquals('expected median of 4 values', 7.1, DataCleaner.median([8.5, 7.1, 6.4, 9.0]))
    }

    @Test
    void powerAssertFailure() {                     // fails: the power assert shows each value
        def amounts = ['£5.00', '£7.50'].collect { DataCleaner.parseAmount(it) }
        assert amounts.sum() == 13.00
    }

    @Test
    void unexpectedException() {                    // an ERROR: the code threw an exception
        DataCleaner.parseAmount('N/A')
    }
}
