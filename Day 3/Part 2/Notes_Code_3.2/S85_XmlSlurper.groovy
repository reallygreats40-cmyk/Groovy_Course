// S85_XmlSlurper.groovy
// XmlSlurper reads XML and lets you navigate it with GPath expressions.
import groovy.xml.XmlSlurper

def root = new XmlSlurper().parse(new File('data/stations.xml'))   // root = <stations>

// 1. Attributes use @, child elements use their names
println "network: ${root.@network}, stations: ${root.station.size()}"
root.station.each { st ->
    def status = st.@status.text() ?: 'online'
    println "${st.@id} ${st.@name.text().padRight(10)} readings=${st.reading.size()} status=${status}"
}

// 2. Values are GPathResults: convert with text(), toInteger(), toBigDecimal()
def leeds = root.station.find { it.@name == 'Leeds' }
def temps = leeds.reading.collect { it.@temp.toBigDecimal() }
def mean = (temps.sum() / temps.size()).setScale(2, java.math.RoundingMode.HALF_UP)
println "Leeds temps ${temps}, mean ${mean}"

// 3. findAll, and '**' to search the whole tree (depth first)
def wet = root.'**'.findAll { it.name() == 'reading' && it.@rain.text() }
             .findAll { it.@rain.toBigDecimal() > 2 }
println "wet days: " + wet.collect { "${it.parent().@name} ${it.@date}" }

// 4. Missing values are empty, not null: test with text()
def missing = root.'**'.findAll { it.name() == 'reading' && !it.@rain.text() }
println "missing rain: " + missing.collect { "${it.parent().@id} ${it.@date}" }
println "note: ${root.station.find { it.@id == 'ST03' }.note.text()}"
println "does ST01 have a note? ${!root.station[0].note.isEmpty()}"
