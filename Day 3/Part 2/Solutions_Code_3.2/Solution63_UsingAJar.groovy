// Solution63_UsingAJar.groovy
// Activity 63: Use the datatools Java library: parse quoted CSV, validate barcodes, create beans.
// Needs lib/datatools.jar on the Build Path.
import datatools.CsvLineParser
import datatools.Ean13
import datatools.StockRecord
import groovy.xml.XmlSlurper

// Step 1: Parse deliveries.csv with CsvLineParser (fields can contain commas inside quotes)
def lines = new File('data/deliveries.csv').readLines()
def header = CsvLineParser.parse(lines[0])
def deliveries = lines.drop(1).collect { [header, CsvLineParser.parse(it)].transpose().collectEntries() }
println "naive split field counts: ${lines.drop(1).collect { it.split(',', -1).size() }}"
println "parser field counts     : ${lines.drop(1).collect { CsvLineParser.parse(it).size() }}"
deliveries.each {
    println "${it.delivery_id} ${it.sku} qty ${it.quantity.padLeft(2)}  notes: ${it.notes ?: '-'}"
}

// Step 2: Validate every barcode in the catalogue with Ean13
def cat = new XmlSlurper().parse(new File('data/catalogue.xml'))
cat.product.each { p ->
    def code = p.barcode.text()
    def ok = Ean13.isValid(code)
    def result = ok ? 'valid' : "INVALID (expected check digit ${Ean13.checkDigit(code.take(12))})"
    println "${p.@sku} ${code} ${result}"
}

// Step 3: Create StockRecord beans (Java class) with the Groovy map constructor
def records = cat.product.findAll { !it.price.isEmpty() }.collect { p ->
    new StockRecord(sku: p.@sku.text(), quantity: p.stock.toInteger(), unitPrice: p.price.toBigDecimal(),
                    active: p.@discontinued != 'true')
}
println "records: ${records.size()}, inactive: ${records.findAll { !it.active }*.sku}"
println "total value of active stock: ${records.findAll { it.active }.sum { it.value() }}"

// Step 4: StockRecord.parse throws a checked ParseException for bad text
['P-200;5;1.50', 'P-201;five;1.50'].each { t ->
    try { println "parsed  ${StockRecord.parse(t)}" }
    catch (java.text.ParseException e) { println "refused ${e.message}" }
}
