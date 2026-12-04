// Solution58_GenerateJson.groovy
// Activity 58: Produce a customer summary as JSON with JsonBuilder and JsonGenerator.
import groovy.json.JsonBuilder
import groovy.json.JsonGenerator
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import java.time.LocalDate
import java.time.format.DateTimeFormatter

def orders = new JsonSlurper().parse(new File('data/orders.json')).orders
                              .findAll { it.status != 'cancelled' }
BigDecimal orderTotal(Map o) { o.lines.sum(0.00) { it.qty.toString().toInteger() * it.price } }

// Step 1: Build the summary as plain maps, one per customer
def customers = orders.groupBy { it.customer.id }.collect { id, os ->
    [id     : id,
     name   : os[0].customer.name,
     email  : os[0].customer.email,
     orders : os*.id,
     total  : os.sum { orderTotal(it) },
     pending: os.count { it.status == 'pending' } ?: null]
}.sort { -it.total }

// Step 2: JsonBuilder for the whole report
def builder = new JsonBuilder()
builder {
    report 'Customer summary'
    customerCount customers.size()
    revenue customers.sum { it.total }
    top customers[0].name
    detail customers
}
new File('output').mkdirs()
new File('output/customers.json').text = builder.toPrettyString()
println builder.toPrettyString().readLines().take(14).join('\n')
println '...'

// Step 3: A compact version with JsonGenerator: no nulls, dates as dd/MM/yyyy
def gen = new JsonGenerator.Options()
        .excludeNulls()
        .addConverter(LocalDate) { LocalDate d -> d.format(DateTimeFormatter.ofPattern('dd/MM/yyyy')) }
        .build()
def brief = customers.collect { it.subMap('id', 'email', 'pending') }
def compact = gen.toJson([generated: LocalDate.of(2026, 11, 10), customers: brief])
println "compact: ${compact}"

// Step 4: Read the file back and check it
def check = new JsonSlurper().parse(new File('output/customers.json'))
println "read back: ${check.customerCount} customers, revenue ${check.revenue}, top '${check.top}'"
assert check.detail*.id == customers*.id
println "check passed: detail ids match"
