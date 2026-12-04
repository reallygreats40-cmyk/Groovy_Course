// Solution66_TransactionParserTest.groovy
// Activity 66: First JUnit tests: check that TransactionParser reads valid lines correctly.
import org.junit.Test
import java.time.LocalDate
import static org.junit.Assert.*

class Solution66_TransactionParserTest {

    // Step 1: a valid line and the map it should produce
    @Test
    void parsesAllFieldsOfAValidLine() {
        def t = TransactionParser.parse('T001,2026-10-01,ACC-1,credit,2500.00,GBP,Income')
        assertEquals('T001', t.id)
        assertEquals(LocalDate.of(2026, 10, 1), t.date)
        assertEquals('ACC-1', t.account)
        assertEquals('credit', t.type)
        assertEquals(2500.00, t.amount)
        assertEquals('GBP', t.currency)
        assertEquals('Income', t.category)
    }

    // Step 2: the types of the converted values
    @Test
    void convertsDateAndAmountToProperTypes() {
        def t = TransactionParser.parse('T002,2026-10-02,ACC-1,debit,45.20,GBP,Food')
        assertTrue(t.date instanceof LocalDate)
        assertTrue(t.amount instanceof BigDecimal)
    }

    // Step 3: values that are cleaned on the way in
    @Test
    void typeIsLowerCasedAndCurrencyUpperCased() {
        def t = TransactionParser.parse('T003,2026-10-03,ACC-1,Debit,12.99,gbp,Entertainment')
        assertEquals('debit', t.type)
        assertEquals('GBP', t.currency)
    }

    @Test
    void poundSignAndThousandsSeparatorAreRemoved() {
        assertEquals(120.00, TransactionParser.parseAmount('£120.00'))
        assertEquals(1250.50, TransactionParser.parseAmount('1,250.50'))
    }

    @Test
    void spacesAroundFieldsAreTrimmed() {
        def t = TransactionParser.parse(' T020 , 2026-11-05 , ACC-9 , credit , 10.00 , GBP , Income ')
        assert t.id == 'T020' && t.account == 'ACC-9' && t.amount == 10.00
    }

    // Step 4: a power assert comparing a whole map
    @Test
    void wholeMapComparedWithPowerAssert() {
        def t = TransactionParser.parse('T011,2026-11-04,ACC-1,debit,64.80,GBP,Food')
        assert t == [id: 'T011', date: LocalDate.of(2026, 11, 4), account: 'ACC-1', type: 'debit',
                     amount: 64.80, currency: 'GBP', category: 'Food']
    }
}
