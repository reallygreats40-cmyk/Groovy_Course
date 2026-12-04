// Solution59_ParseXml.groovy
// Activity 59: Read the product catalogue from XML with XmlSlurper and GPath.
import groovy.xml.XmlSlurper

// Step 1: Parse and read the root attributes
def cat = new XmlSlurper().parse(new File('data/catalogue.xml'))
println "catalogue in ${cat.@currency}, updated ${cat.@updated}, ${cat.product.size()} products"

// Step 2: One line per product: sku, category, name, price (or 'no price'), stock, supplier
cat.product.each { p ->
    def price = p.price.text() ? p.price.toBigDecimal() : null
    def flag = p.@discontinued == 'true' ? ' DISCONTINUED' : ''
    def priceText = price == null ? 'no price' : price.toString()
    println "${p.@sku} ${p.@category.text().padRight(7)} ${p.name.text().padRight(20)} " +
            "${priceText.padLeft(8)} stock ${p.stock.text().padLeft(3)} supplier ${p.supplier.@ref}${flag}"
}

// Step 3: Problems: missing price, discontinued, out of stock
println "missing price : ${cat.product.findAll { it.price.isEmpty() }.collect { it.@sku.text() }}"
println "discontinued  : ${cat.product.findAll { it.@discontinued == 'true' }.collect { it.@sku.text() }}"
println "out of stock  : ${cat.product.findAll { it.stock.toInteger() == 0 }.collect { it.@sku.text() }}"

// Step 4: Stock value by category, for priced and active products only
def priced = cat.product.findAll { !it.price.isEmpty() && it.@discontinued != 'true' }
def byCat = priced.groupBy { it.@category.text() }.collectEntries { c, ps ->
    [c, ps.sum { it.price.toBigDecimal() * it.stock.toInteger() }]
}
println "stock value   : ${byCat}"

// Step 5: Search the whole tree: all supplier references, and products from S02
println "suppliers     : ${cat.'**'.findAll { it.name() == 'supplier' }.collect { it.@ref.text() }.unique()}"
println "from S02      : ${cat.product.findAll { it.supplier.@ref == 'S02' }.collect { it.name.text() }}"
