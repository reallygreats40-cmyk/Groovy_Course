// S96_DataCleanerTest.groovy
// A JUnit 4 test class. Each method marked @Test is one test.
// Run in Eclipse: right-click the file > Run As > JUnit Test (needs the JUnit 4 library).
import org.junit.Test
import static org.junit.Assert.*

class S96_DataCleanerTest {

    @Test
    void normaliseNameTrimsAndCapitalises() {
        assertEquals('Ada Lovelace', DataCleaner.normaliseName('  ada   LOVELACE '))
    }

    @Test
    void normaliseNameTurnsNullIntoEmptyText() {
        assertEquals('', DataCleaner.normaliseName(null))
    }

    @Test
    void parseAmountRemovesSymbolsAndSeparators() {
        assertEquals(1234.50, DataCleaner.parseAmount('£1,234.50'))
        assertEquals(-12.00, DataCleaner.parseAmount('(12.00)'))
    }

    @Test
    void medianOfOddAndEvenLists() {
        assertEquals(7.1, DataCleaner.median([8.5, 7.1, 6.4]))
        assertEquals(7.8, DataCleaner.median([8.5, 7.1, 6.4, 9.0]))
    }

    @Test
    void bandBoundaries() {
        // Boundaries are where mistakes hide: test the values on each side
        assertEquals('freezing', DataCleaner.band(-0.1))
        assertEquals('cold', DataCleaner.band(0))
        assertEquals('mild', DataCleaner.band(10))
        assertEquals('warm', DataCleaner.band(20))
    }

    @Test
    void groovyAssertWorksInsideTests() {
        def rows = [[id: 1], [id: 2], [id: 1]]
        assert DataCleaner.dedupe(rows, 'id')*.id == [1, 2]
        assertTrue('original list must not change', rows.size() == 3)
    }

    @Test
    void bigDecimalScaleInEquality() {
        // Pitfall: Java's equals() compares BigDecimal scale too (5.0 is not 5.00),
        // but Groovy's == uses compareTo(), so a Groovy assert treats them as equal.
        assert 5.0 == 5.00
        assertFalse(5.0.equals(5.00))
        assertEquals(0, 5.0.compareTo(5.00))
    }
}
