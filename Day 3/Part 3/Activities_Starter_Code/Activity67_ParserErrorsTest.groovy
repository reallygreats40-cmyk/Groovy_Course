// Activity67_ParserErrorsTest.groovy
// Activity 67: Test that bad input is refused with the right exception and message.
import org.junit.After
import org.junit.Before
import org.junit.Test
import static org.junit.Assert.*

class Activity67_ParserErrorsTest {

    Map<String, String> lineById
    File copy

    // Step 1: @Before: copy data/transactions.csv to a temporary file
    //         (File.createTempFile) and build lineById: id -> whole line (skip the header).
    //         @After: delete the temporary file.
    @Before
    void loadLines() {
        // TODO
        lineById = [:]
    }

    @After
    void deleteCopy() {
        // TODO
    }

    // Step 2 (example, already complete): a blank amount is refused with a clear message
    @Test
    void blankAmountIsRefused() {
        def e = assertThrows(IllegalArgumentException) {
            TransactionParser.parse('T005,2026-10-07,ACC-2,debit,,GBP,Food')
        }
        assertEquals('amount is blank', e.message)
    }

    // Step 2 (continued): write similar tests for T009 (text amount), T010 (impossible date:
    //         also check e.cause is not null) and T007 (unknown type), using lineById
    // TODO

    // Step 3: A table-driven test with four invalid lines and the expected messages:
    //         6 fields, blank id, negative amount, date written as 01/11/2026
    // TODO

    // Step 4: Count how many of the lines in lineById parse without an exception (expect 9)
    // TODO
}
