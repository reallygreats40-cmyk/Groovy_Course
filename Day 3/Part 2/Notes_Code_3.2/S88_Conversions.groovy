// S88_Conversions.groovy
// Data pipelines often convert between formats: XML -> JSON, JSON -> XML, CSV -> JSON.
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import groovy.xml.MarkupBuilder
import groovy.xml.XmlSlurper

// 1. XML -> JSON: read with XmlSlurper, build plain maps, write with JsonOutput
def root = new XmlSlurper().parse(new File('data/stations.xml'))
def stations = root.station.findAll { it.reading.size() > 0 }.collect { st ->
    [id: st.@id.text(), name: st.@name.text(),
     readings: st.reading.collect { r ->
         def rain = r.@rain.text() ? r.@rain.toBigDecimal() : null       // empty -> null
         [date: r.@date.text(), temp: r.@temp.toBigDecimal(), rain: rain]
     }]
}
def json = JsonOutput.toJson([network: root.@network.text(), stations: stations])
println "XML -> JSON: ${json.take(110)}..."

// 2. JSON -> XML: read with JsonSlurper, write with MarkupBuilder
def events = new JsonSlurper().parse(new File('data/events.json')).events
def w = new StringWriter()
new MarkupBuilder(w).purchases {
    events.findAll { it.type == 'purchase' }.each { e ->
        purchase(id: e.id, user: e.user, value: e.value)
    }
}
println "JSON -> XML:\n${w}"

// 3. CSV -> JSON: header row gives the keys
def csv = '''station,date,temp
ST01,2026-11-01,8.5
ST02,2026-11-01,9.0'''
def lines = csv.readLines()
def keys = lines[0].split(',')
def rows = lines.drop(1).collect { [keys, it.split(',')].transpose().collectEntries() }
println "CSV -> JSON: ${JsonOutput.toJson(rows)}"
