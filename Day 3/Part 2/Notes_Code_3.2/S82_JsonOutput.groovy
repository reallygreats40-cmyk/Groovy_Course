// S82_JsonOutput.groovy
// JsonOutput converts Groovy values (maps, lists, objects) into JSON text.
import groovy.json.JsonOutput
import groovy.transform.Canonical

// 1. Maps and lists become JSON objects and arrays
def summary = [region: 'North', orders: 3, total: 152.97, tags: ['q4', 'uk'], manager: null]
def json = JsonOutput.toJson(summary)
println json

// 2. prettyPrint adds indentation for people to read
println JsonOutput.prettyPrint(json)

// 3. Objects are converted through their properties
@Canonical
class Station { String id; String name; BigDecimal elevation }
println JsonOutput.toJson(new Station('ST01', 'Leeds', 63))
println JsonOutput.toJson([new Station('ST01', 'Leeds', 63), new Station('ST02', 'York', 17)])

// 4. Special characters are escaped for you
println JsonOutput.toJson([note: 'He said "hello"\nthen left'])

// 5. Write JSON to a file
new File('output').mkdirs()
new File('output/summary.json').text = JsonOutput.prettyPrint(json)
println "written: output/summary.json (${new File('output/summary.json').length()} bytes)"
