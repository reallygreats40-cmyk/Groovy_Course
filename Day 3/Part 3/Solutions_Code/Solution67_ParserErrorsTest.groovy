// Solution67_ParserErrorsTest.groovy
// Activity 67: Test that bad input is refused with the right exception and message,
// using a fixture that reads the real data file before each test.
import org.junit.After
import org.junit.Before
import org.junit.Test
import static org.junit.Assert.*

class Solution67_ParserErrorsTest {

    Map<String, String> lineById
    File copy

    // Step 1: fixture: a temporary copy of the data, indexed by id
    @Before
    void loadLines() {
        copy = File.createTempFile('transactions', '.csv')
        copy.text = new File('data/transactions.csv').text
        lineById = copy.readLines().drop(1).collectEntries { [it.split(',')[0], it] }
    }

    @After
    void deleteCopy() {
        copy.delete()
    }

    // Step 2: one test per kind of bad input
    @Test
    void blankAmountIsRefused() {
        def e = assertThrows(IllegalArgumentException) { TransactionParser.parse(lineById.T005) }
        assertEquals('amount is blank', e.message)
    }

    @Test
    void textAmountIsRefused() {
        def e = assertThrows(IllegalArgumentException) { TransactionParser.parse(lineById.T009) }
        assertEquals("bad amount 'n/a'", e.message)
    }

    @Test
    void impossibleDateIsRefusedAndKeepsTheCause() {
        def e = assertThrows(IllegalArgumentException) { TransactionParser.parse(lineById.T010) }
        assertEquals("bad date '2026-11-31'", e.message)
        assertNotNull('the original exception is kept as the cause', e.cause)
    }

    @Test
    void unknownTypeIsRefused() {
        def e = assertThrows(IllegalArgumentException) { TransactionParser.parse(lineById.T007) }
        assertTrue(e.message.contains('transfer'))
    }

    // Step 3: a table of further cases built in the test
    @Test
    void tableOfInvalidLines() {
        def cases = [
            ['T1,2026-11-01,ACC-1,debit,5.00,GBP'             , 'expected 7 fields but found 6'],
            [',2026-11-01,ACC-1,debit,5.00,GBP,Food'          , 'id is blank'],
            ['T2,2026-11-01,ACC-1,debit,-5.00,GBP,Food'       , "negative amount '-5.00'"],
            ['T3,01/11/2026,ACC-1,debit,5.00,GBP,Food'        , "bad date '01/11/2026'"]
        ]
        cases.each { line, expected ->
            def e = assertThrows(IllegalArgumentException) { TransactionParser.parse(line) }
            assertEquals("message for: ${line}".toString(), expected, e.message)
        }
    }

    // Step 4: count how many lines of the real file are valid
    @Test
    void nineOfThirteenUniqueIdsAreValid() {
        def valid = lineById.values().count { line ->
            try { TransactionParser.parse(line); true } catch (IllegalArgumentException e) { false }
        }
        assertEquals(9, valid)
    }
}
