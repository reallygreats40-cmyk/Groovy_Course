// S86_XmlParserAndUpdating.groovy
// XmlParser gives a tree of Node objects that you can CHANGE and write back out.
import groovy.xml.XmlParser
import groovy.xml.XmlNodePrinter

def root = new XmlParser().parse(new File('data/stations.xml'))

// 1. Navigation is similar to XmlSlurper; attributes come from attribute() or '@'
println "first station: ${root.station[0].'@name'}, readings: ${root.station[0].reading.size()}"

// 2. Change an attribute, add a child, remove a node
def york = root.station.find { it.'@id' == 'ST02' }
york.reading.find { it.'@rain' == '' }.'@rain' = '0.0'                 // fill the gap
def leeds = root.station.find { it.'@id' == 'ST01' }
leeds.appendNode('reading', [date: '2026-11-04', temp: '5.9', rain: '3.3'])
def offline = root.station.find { it.'@status' == 'offline' }
root.remove(offline)

// 3. Print the changed tree with XmlNodePrinter and save it
def sw = new StringWriter()
def printer = new XmlNodePrinter(new PrintWriter(sw), '  ')
printer.preserveWhitespace = true
printer.print(root)
def xml = sw.toString()
new File('output').mkdirs()
new File('output/stations_clean.xml').text = xml
println xml.readLines().take(9).join('\n')
println "..."
println "stations now: ${root.station.size()}, ST01 readings: ${root.station[0].reading.size()}"
