// Activity64_IntegratedPipeline.groovy
// Activity 64: Combine XML, JSON, CSV and Java classes into a stock reconciliation pipeline.
// Needs lib/datatools.jar on the Build Path.
import datatools.CsvLineParser
import datatools.Ean13
import groovy.json.JsonGenerator
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import groovy.xml.MarkupBuilder
import groovy.xml.XmlSlurper
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import java.time.temporal.ChronoUnit

def TODAY = LocalDate.of(2026, 11, 10)
// Reuse your formatters and toDate method from Activity 61 here.
// TODO

// Step 1: Products from catalogue.xml as a map sku -> [sku, name, opening (stock),
//         price (or null), active, barcodeOk (Ean13.isValid)]
// TODO

// Step 2: Deliveries from deliveries.csv (CsvLineParser): add each quantity to
//         delivered[sku] (a map withDefault { 0 }), ignoring discontinued products
// TODO

// Step 3: Orders from orders.json, excluding cancelled: shipped lines go to shipped[sku],
//         pending lines to committed[sku]; collect 'order/sku' for skus not in the catalogue;
//         find the age in days of the oldest pending order
// TODO

// Step 4: For each product: onHand = opening + delivered - shipped,
//         available = onHand - committed, value = price x onHand (null if no price),
//         issues: 'invalid barcode', 'no price', 'discontinued', 'over-committed'
// TODO

// Step 5: Write output/stock_report.json (JsonGenerator: excludeNulls, exclude 'barcodeOk')
//         and output/stock_report.xml (MarkupBuilder: one <product> with <issue> children);
//         print one line per product, the unknown lines, the oldest pending age and the stock value
// TODO
