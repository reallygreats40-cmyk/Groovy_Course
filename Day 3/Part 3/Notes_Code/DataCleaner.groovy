// DataCleaner.groovy
// The CODE UNDER TEST for topic 3.4: small, pure methods that are easy to test.

class DataCleaner {

    /** Trims, collapses repeated spaces and capitalises each word. null gives ''. */
    static String normaliseName(String raw) {
        if (raw == null) return ''
        raw.trim().split(/\s+/).findAll().collect { it.toLowerCase().capitalize() }.join(' ')
    }

    /** '£1,234.50' -> 1234.50; '(12.00)' (accounting style) -> -12.00. Blank text is refused. */
    static BigDecimal parseAmount(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException('amount is blank')
        }
        def t = text.trim()
        boolean negative = t.startsWith('(') && t.endsWith(')')
        def digits = t.replaceAll(/[£$,()\s]/, '')
        if (!digits.isBigDecimal()) throw new IllegalArgumentException("not an amount: '${text}'")
        def value = digits.toBigDecimal()
        negative ? -value : value
    }

    /** Middle value of a list (average of the two middle values for an even count). */
    static BigDecimal median(List<BigDecimal> values) {
        if (!values) throw new IllegalArgumentException('median of an empty list')
        def s = values.sort(false)
        int mid = s.size().intdiv(2)
        s.size() % 2 ? s[mid] : (s[mid - 1] + s[mid]) / 2
    }

    /** Temperature band: below 0 freezing, below 10 cold, below 20 mild, otherwise warm. */
    static String band(BigDecimal temp) {
        if (temp < 0) return 'freezing'
        if (temp < 10) return 'cold'
        if (temp < 20) return 'mild'
        'warm'
    }

    /** Keeps the first row for each value of the key column. */
    static List<Map> dedupe(List<Map> rows, String key) {
        rows.unique(false) { it[key] }
    }
}
