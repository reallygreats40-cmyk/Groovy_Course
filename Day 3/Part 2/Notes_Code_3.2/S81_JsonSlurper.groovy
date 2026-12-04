// S81_JsonSlurper.groovy
// JsonSlurper turns JSON text into ordinary Groovy maps and lists.
import groovy.json.JsonSlurper

def slurper = new JsonSlurper()

// 1. Parse a JSON string: objects become Maps, arrays become Lists
def text = '{"name": "Ada", "age": 36, "score": 91.5, "tags": ["admin", "beta"], "manager": null}'
def obj = slurper.parseText(text)
println "name=${obj.name}, age=${obj.age}, tags=${obj.tags}, manager=${obj.manager}"
println "types: " + [obj, obj.age, obj.score, obj.tags].collect { it.getClass().simpleName }

// 2. Parse a file and navigate with GPath (dots and indexes)
def doc = slurper.parse(new File('data/events.json'))
println "source: ${doc.source}, events: ${doc.events.size()}"
println "first page: ${doc.events[0].page}, its OS: ${doc.events[0].device.os}"

// 3. Spread operator and safe navigation for nested or missing values
println "all users: ${doc.events*.user}"
println "all OS:    ${doc.events*.device*.os}"            // null device gives null
println "OS of event 6: ${doc.events[5].device?.os ?: 'unknown'}"

// 4. Everything you know about lists and maps now applies
def purchases = doc.events.findAll { it.type == 'purchase' }
println "purchases: ${purchases*.id}, revenue ${purchases.sum { it.value }}"
def avgMs = doc.events.groupBy { it.type }.collectEntries { t, evs -> [t, evs.sum { it.ms } / evs.size()] }
println "avg ms by type: ${avgMs}"
