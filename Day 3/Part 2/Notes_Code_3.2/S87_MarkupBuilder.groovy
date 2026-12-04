// S87_MarkupBuilder.groovy
// MarkupBuilder writes XML (or HTML) with a DSL that mirrors the output.
import groovy.xml.MarkupBuilder

def readings = [
    [station: 'ST01', date: '2026-11-01', temp: 8.5, rain: 2.4],
    [station: 'ST01', date: '2026-11-02', temp: 7.1, rain: 0.0],
    [station: 'ST02', date: '2026-11-01', temp: 9.0, rain: 1.2]
]

def writer = new StringWriter()
def xml = new MarkupBuilder(writer)
xml.mkp.xmlDeclaration(version: '1.0', encoding: 'UTF-8')
xml.summary(generated: '2026-11-10') {                 // element with an attribute
    readings.groupBy { it.station }.each { id, rows ->
        station(id: id, count: rows.size()) {          // nested elements from data
            rows.each { r ->
                reading(date: r.date) {
                    temp(r.temp)                       // element with text content
                    rain(r.rain)
                }
            }
        }
    }
    comment('Values & units are metric')               // & is escaped automatically
}
println writer

// The same builder style produces HTML
def html = new StringWriter()
new MarkupBuilder(html).table {
    tr { th('Station'); th('Mean temp') }
    readings.groupBy { it.station }.each { id, rows ->
        tr { td(id); td(rows.sum { it.temp } / rows.size()) }
    }
}
println html
