// S84_JsonGenerator.groovy
// JsonGenerator controls HOW values are written: nulls, dates, field names, custom types.
import groovy.json.JsonGenerator
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.math.RoundingMode

def UK_DATE = DateTimeFormatter.ofPattern('dd/MM/yyyy')

def records = [
    [id: 1, user: 'u101', when: LocalDate.of(2026, 11, 1), value: 49.99, debug: 'x1'],
    [id: 2, user: null,   when: LocalDate.of(2026, 11, 2), value: null,  debug: 'x2']
]

def defaultJson = new JsonGenerator.Options().build()
// Without a converter, a LocalDate is expanded into all of its properties
println "default : ${defaultJson.toJson(records[1]).take(95)}..."

def clean = new JsonGenerator.Options()
        .excludeNulls()                                   // drop null values
        .excludeFieldsByName('debug')                     // drop internal fields
        .addConverter(LocalDate) { LocalDate d -> d.format(UK_DATE) }
        .build()
println "clean   : ${clean.toJson(records)}"

// A converter can also change the representation of BigDecimal values
def money = new JsonGenerator.Options()
        .addConverter(BigDecimal) { BigDecimal v -> v.setScale(2, RoundingMode.HALF_UP).toPlainString() }
        .excludeNulls()
        .build()
println "money   : ${money.toJson([price: 4.5, tax: 0.9])}"
