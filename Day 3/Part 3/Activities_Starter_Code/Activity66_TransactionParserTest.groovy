// Activity66_TransactionParserTest.groovy
// Activity 66: First JUnit tests: check that TransactionParser reads valid lines correctly.
// Setup: Build Path > Add Libraries... > JUnit > JUnit 4. Run: Run As > JUnit Test.
import org.junit.Test
import java.time.LocalDate
import static org.junit.Assert.*

class Activity66_TransactionParserTest {

    // Step 1 (example, already complete): a valid line gives the expected id and type
    @Test
    void parsesIdAndType() {
        def t = TransactionParser.parse('T001,2026-10-01,ACC-1,credit,2500.00,GBP,Income')
        assertEquals('T001', t.id)
        assertEquals('credit', t.type)
    }

    // Step 2: Extend the test above (or write a new one) to check ALL seven fields,
    //         including date == LocalDate.of(2026, 10, 1) and amount == 2500.00
    // TODO

    // Step 3: Test that date is a LocalDate and amount a BigDecimal (assertTrue + instanceof)
    // TODO

    // Step 4: Test the cleaning rules: 'Debit' -> 'debit', 'gbp' -> 'GBP',
    //         '£120.00' -> 120.00, '1,250.50' -> 1250.50, spaces around fields are trimmed
    // TODO

    // Step 5: Compare a whole parsed map with a Groovy power assert: assert t == [id: ..., ...]
    // TODO
}
