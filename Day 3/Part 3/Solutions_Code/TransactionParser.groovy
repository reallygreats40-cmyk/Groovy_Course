// TransactionParser.groovy
// Code under test for Activities 66 and 67: turns one CSV line into a transaction map,
// or throws IllegalArgumentException with a message that explains the problem.
import java.time.LocalDate
import java.time.format.DateTimeParseException

class TransactionParser {

    static final List<String> TYPES = ['credit', 'debit']

    static Map parse(String line) {
        def f = line.split(',', -1)
        if (f.size() != 7) throw new IllegalArgumentException("expected 7 fields but found ${f.size()}")
        if (!f[0].trim()) throw new IllegalArgumentException('id is blank')
        [id      : f[0].trim(),
         date    : parseDate(f[1]),
         account : f[2].trim(),
         type    : parseType(f[3]),
         amount  : parseAmount(f[4]),
         currency: f[5].trim().toUpperCase(),
         category: f[6].trim()]
    }

    static LocalDate parseDate(String text) {
        try {
            LocalDate.parse(text.trim())
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("bad date '${text}'", e)
        }
    }

    static String parseType(String text) {
        def t = text.trim().toLowerCase()
        if (!(t in TYPES)) throw new IllegalArgumentException("unknown type '${text}'")
        t
    }

    static BigDecimal parseAmount(String text) {
        def t = text.trim().replaceAll(/[£,]/, '')
        if (!t) throw new IllegalArgumentException('amount is blank')
        if (!t.isBigDecimal()) throw new IllegalArgumentException("bad amount '${text}'")
        def value = t.toBigDecimal()
        if (value < 0) throw new IllegalArgumentException("negative amount '${text}'")
        value
    }
}
