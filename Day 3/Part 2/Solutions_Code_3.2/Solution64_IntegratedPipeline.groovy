// Solution64_IntegratedPipeline.groovy
// Activity 64: Combine XML, JSON, CSV and Java classes into a stock reconciliation pipeline.
// Needs lib/datatools.jar on the Build Path.
import datatools.CsvLineParser
import datatools.Ean13
import groovy.json.JsonGenerator
import groovy.json.JsonSlurper
import groovy.xml.MarkupBuilder
import groovy.xml.XmlSlurper
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import java.time.temporal.ChronoUnit

def TODAY = LocalDate.of(2026, 11, 10)
def FORMATS = [DateTimeFormatter.ISO_LOCAL_DATE,
               DateTimeFormatter.ofPattern('dd/MM/uuuu').withResolverStyle(ResolverStyle.STRICT),
               DateTimeFormatter.ofPattern('d MMM uuuu', Locale.UK).withResolverStyle(ResolverStyle.STRICT)]
LocalDate toDate(String t, List fs) {
    if (t.contains('T')) return LocalDateTime.parse(t).toLocalDate()
    for (f in fs) { try { return LocalDate.parse(t, f) } catch (e) { } }
    throw new IllegalArgumentException("Unknown date: ${t}")
}

// Step 1: Products from XML (catalogue stock is the opening balance)
def products = new XmlSlurper().parse(new File('data/catalogue.xml')).product.collectEntries { p ->
    [p.@sku.text(), [sku: p.@sku.text(), name: p.name.text(), opening: p.stock.toInteger(),
                     price: p.price.text() ? p.price.toBigDecimal() : null,
                     active: p.@discontinued != 'true', barcodeOk: Ean13.isValid(p.barcode.text())]]
}

// Step 2: Deliveries from CSV (Java parser); deliveries of discontinued products are ignored
def csv = new File('data/deliveries.csv').readLines()
def head = CsvLineParser.parse(csv[0])
def delivered = [:].withDefault { 0 }
csv.drop(1).collect { [head, CsvLineParser.parse(it)].transpose().collectEntries() }.each { d ->
    if (products[d.sku]?.active) delivered[d.sku] += d.quantity.toInteger()
}

// Step 3: Orders from JSON: shipped orders reduce stock, pending orders are committed
def orders = new JsonSlurper().parse(new File('data/orders.json')).orders
def shipped = [:].withDefault { 0 }, committed = [:].withDefault { 0 }
def unknown = [] as Set
orders.findAll { it.status != 'cancelled' }.each { o ->
    o.lines.each { l ->
        if (!products.containsKey(l.sku)) { unknown << "${o.id}/${l.sku}".toString(); return }
        (o.status == 'shipped' ? shipped : committed)[l.sku] += l.qty.toString().toInteger()
    }
}
def oldest = orders.findAll { it.status == 'pending' }
                   .collect { ChronoUnit.DAYS.between(toDate(it.date, FORMATS), TODAY) }.max()

// Step 4: Reconcile each product
def rows = products.values().collect { p ->
    int onHand = p.opening + delivered[p.sku] - shipped[p.sku]
    int available = onHand - committed[p.sku]
    def issues = []
    if (!p.barcodeOk) issues << 'invalid barcode'
    if (p.price == null) issues << 'no price'
    if (!p.active) issues << 'discontinued'
    if (available < 0) issues << 'over-committed'
    p + [delivered: delivered[p.sku], shipped: shipped[p.sku], committed: committed[p.sku],
         onHand: onHand, available: available, value: p.price ? p.price * onHand : null, issues: issues]
}

// Step 5: Write JSON (no nulls) and XML, and print a summary
new File('output').mkdirs()
def gen = new JsonGenerator.Options().excludeNulls().excludeFieldsByName('barcodeOk')
        .addConverter(LocalDate) { LocalDate d -> d.toString() }.build()
new File('output/stock_report.json').text = groovy.json.JsonOutput.prettyPrint(
        gen.toJson([date: TODAY, products: rows, unknownLines: unknown.sort()]))
def w = new StringWriter()
new MarkupBuilder(w).stockReport(date: TODAY) {
    rows.each { r ->
        product(sku: r.sku, onHand: r.onHand, available: r.available) { r.issues.each { issue(it) } }
    }
}
new File('output/stock_report.xml').text = w.toString()

rows.each { r ->
    def n = { v, width = 2 -> v.toString().padLeft(width) }                 // right-align a number
    println "${r.sku} open ${n(r.opening)} +del ${n(r.delivered)} -ship ${n(r.shipped)} = ${n(r.onHand)}  " +
            "committed ${n(r.committed)} available ${n(r.available, 3)}  ${r.issues.join(', ')}"
}
println "unknown order lines: ${unknown}"
println "oldest pending order: ${oldest} days"
println "stock value (priced items): ${rows.findAll { it.value != null }.sum { it.value }}"
println "files: output/stock_report.json (${new File('output/stock_report.json').length()} bytes), " +
        "output/stock_report.xml (${new File('output/stock_report.xml').length()} bytes)"
