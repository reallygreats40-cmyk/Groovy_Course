// S99_PipelineStepTest.groovy
// Testing a pipeline step: give it a small, hand-made input whose answer you know.
import org.junit.Test
import static org.junit.Assert.*

class S99_PipelineStepTest {

    // The step under test: mean temperature per band, ignoring rows with no temperature
    static Map<String, BigDecimal> meanByBand(List<Map> rows) {
        rows.findAll { it.temp != null }
            .groupBy { DataCleaner.band(it.temp) }
            .collectEntries { band, rs -> [band, rs.sum { it.temp } / rs.size()] }
    }

    @Test
    void groupsAndAveragesEachBand() {
        // Given: a small input
        def rows = [[temp: -2.0], [temp: 4.0], [temp: 6.0], [temp: 15.0]]
        // When: the step runs
        def result = meanByBand(rows)
        // Then: the result is exactly what we worked out by hand
        assertEquals([freezing: -2.0, cold: 5.0, mild: 15.0], result)
    }

    @Test
    void missingTemperaturesAreIgnored() {
        assertEquals([cold: 4.0], meanByBand([[temp: 4.0], [temp: null]]))
    }

    @Test
    void emptyInputGivesEmptyResult() {
        assertTrue(meanByBand([]).isEmpty())
    }

    @Test
    void tableOfCases() {
        // Table-driven test: one row per case, input and expected output
        def cases = [[-5, 'freezing'], [0, 'cold'], [9.99, 'cold'], [10, 'mild'], [25, 'warm']]
        cases.each { input, expected ->
            assertEquals("band of ${input}".toString(), expected, DataCleaner.band(input as BigDecimal))
        }
    }
}
