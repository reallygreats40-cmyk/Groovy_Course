// S97_FixturesAndExceptionsTest.groovy
// Fixtures prepare data before each test (@Before) and clean up afterwards (@After).
// assertThrows checks that bad input is refused with the right exception.
import org.junit.After
import org.junit.Before
import org.junit.Test
import static org.junit.Assert.*

class S97_FixturesAndExceptionsTest {

    File tempFile
    List<Map> rows

    @Before
    void createTestData() {                               // runs before EVERY test
        tempFile = File.createTempFile('readings', '.csv')
        tempFile.text = 'station,temp\nST01,8.5\nST02,9.0\nST01,7.1\n'
        rows = tempFile.readLines().drop(1).collect { line ->
            def f = line.split(',')
            [station: f[0], temp: f[1].toBigDecimal()]
        }
    }

    @After
    void removeTestData() {                               // runs after EVERY test, even a failing one
        tempFile.delete()
    }

    @Test
    void fixtureProvidesThreeRows() {
        assertEquals(3, rows.size())
    }

    @Test
    void dedupeKeepsFirstRowPerStation() {
        def result = DataCleaner.dedupe(rows, 'station')
        assertEquals(['ST01', 'ST02'], result*.station)
        assertEquals(8.5, result[0].temp)
    }

    @Test
    void blankAmountIsRefused() {
        def e = assertThrows(IllegalArgumentException) { DataCleaner.parseAmount('  ') }
        assertEquals('amount is blank', e.message)
    }

    @Test
    void textIsNotAnAmount() {
        def e = assertThrows(IllegalArgumentException) { DataCleaner.parseAmount('twelve') }
        assertTrue(e.message.contains('twelve'))
    }

    @Test(expected = IllegalArgumentException)          // older style: the whole test must throw
    void medianOfEmptyListIsRefused() {
        DataCleaner.median([])
    }
}
