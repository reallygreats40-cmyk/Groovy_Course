// Solution60_GenerateXml.groovy
// Activity 60: Write a reorder request with MarkupBuilder, and update the catalogue with XmlParser.
import groovy.xml.MarkupBuilder
import groovy.xml.XmlNodePrinter
import groovy.xml.XmlParser
import groovy.xml.XmlSlurper

def cat = new XmlSlurper().parse(new File('data/catalogue.xml'))

// Step 1: Products to reorder: active, with stock below 15
def toOrder = cat.product.findAll { it.@discontinued != 'true' && it.stock.toInteger() < 15 }.collect { p ->
    [sku: p.@sku.text(), name: p.name.text(), stock: p.stock.toInteger(), supplier: p.supplier.@ref.text(),
     price: p.price.text() ? p.price.toBigDecimal() : null]
}

// Step 2: MarkupBuilder: one <supplier> element per supplier, one <item> per product
def w = new StringWriter()
def xml = new MarkupBuilder(w)
xml.mkp.xmlDeclaration(version: '1.0', encoding: 'UTF-8')
xml.reorder(date: '2026-11-10', items: toOrder.size()) {
    toOrder.groupBy { it.supplier }.each { sup, items ->
        supplier(ref: sup) {
            items.each { i ->
                item(sku: i.sku) {
                    name(i.name)
                    quantity(30 - i.stock)               // bring stock up to 30
                    if (i.price != null) estimatedCost((30 - i.stock) * i.price)
                }
            }
        }
    }
}
new File('output').mkdirs()
new File('output/reorder.xml').text = w.toString()
println w

// Step 3: XmlParser: raise Tea prices by 5%, add a price where it is missing, drop discontinued
def root = new XmlParser().parse(new File('data/catalogue.xml'))
root.product.findAll { it.'@category' == 'Tea' && it.price }.each { p ->
    def old = p.price[0].text().toBigDecimal()
    p.price[0].value = (old * 1.05).setScale(2, java.math.RoundingMode.HALF_UP).toString()
}
root.product.findAll { !it.price }.each { p ->
    def node = new Node(null, 'price', [status: 'estimate'], '2.95')
    p.children().add(2, node)                             // after <name> and <barcode>
}
root.product.findAll { it.'@discontinued' == 'true' }.each { root.remove(it) }

// Step 4: Write the updated catalogue
def sw = new StringWriter()
def printer = new XmlNodePrinter(new PrintWriter(sw), '  ')
printer.preserveWhitespace = true
printer.print(root)
new File('output/catalogue_updated.xml').text = sw.toString()

// Step 5: Check the result by reading it again
def check = new XmlSlurper().parse(new File('output/catalogue_updated.xml'))
println "updated catalogue: ${check.product.size()} products"
check.product.findAll { it.@category == 'Tea' }.each {
    println "  ${it.@sku} ${it.price} ${it.price.@status.text()}"
}
