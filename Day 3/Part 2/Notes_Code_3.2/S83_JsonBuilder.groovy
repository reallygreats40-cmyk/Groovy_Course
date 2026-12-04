// S83_JsonBuilder.groovy
// JsonBuilder builds JSON with a DSL whose structure mirrors the output.
import groovy.json.JsonBuilder
import groovy.json.JsonSlurper

// Pitfall: inside the builder, a name such as 'events' refers to a LOCAL VARIABLE
// with that name if one exists, so the data variable is called allEvents.
def allEvents = new JsonSlurper().parse(new File('data/events.json')).events

def builder = new JsonBuilder()
builder {
    report 'Event summary'
    generated '2026-11-10'
    totals {
        events allEvents.size()
        users allEvents*.user.findAll().unique().size()
        revenue allEvents.findAll { it.value }.sum { it.value }
    }
    // A list of objects: pass a collection and a closure that builds each item
    byType allEvents.groupBy { it.type }.collect { type, evs ->
        def share = evs.count { it.device?.mobile } / evs.size()
        [type: type, count: evs.size(), mobileShare: share.setScale(2, java.math.RoundingMode.HALF_UP)]
    }
}
println builder.toString()                   // compact; toPrettyString() indents it

// The builder's content is plain data, so it can be inspected directly
println "keys: ${builder.content.keySet()}"
