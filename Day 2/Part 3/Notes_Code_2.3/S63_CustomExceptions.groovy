// S63_CustomExceptions.groovy
// Your own exception classes name the problem in business terms and can
// carry extra details. A shared base class lets callers catch them all.

class DataException extends RuntimeException {             // base for all data problems
    String recordId
    DataException(String recordId, String message) {
        super("${recordId}: ${message}".toString())
        this.recordId = recordId
    }
}
class InvalidValueException extends DataException {
    String field
    InvalidValueException(String recordId, String field, String value) {
        super(recordId, "invalid ${field} '${value}'")
        this.field = field
    }
}
class MissingValueException extends DataException {
    MissingValueException(String recordId, String field) { super(recordId, "missing ${field}") }
}

BigDecimal parseRevenue(List f) {
    if (!f[4]) throw new MissingValueException(f[0], 'quantity')
    if (!f[4].isInteger()) throw new InvalidValueException(f[0], 'quantity', f[4])
    f[4].toInteger() * f[5].toBigDecimal()
}

def rows = [['1001', '2026-11-02', 'North', 'Widget', '4', '2.50'],
            ['1006', '2026-11-04', 'West', 'Widget', '', '2.50'],
            ['1008', '2026-11-05', 'East', 'Gadget', 'two', '19.99']]
for (f in rows) {
    try {
        println "${f[0]} revenue ${parseRevenue(f)}"
    } catch (InvalidValueException e) {                     // most specific first
        println "INVALID  ${e.message} (field ${e.field})"
    } catch (DataException e) {                             // any other data problem
        println "PROBLEM  ${e.message} (${e.class.simpleName})"
    }
}
