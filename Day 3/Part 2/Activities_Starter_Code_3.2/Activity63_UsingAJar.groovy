// Activity63_UsingAJar.groovy
// Activity 63: Use the datatools Java library: parse quoted CSV, validate barcodes, create beans.
// First add lib/datatools.jar to the Build Path:
//   right-click the project > Build Path > Add External Archives... (or Add JARs...)
import datatools.CsvLineParser
import datatools.Ean13
import datatools.StockRecord
import groovy.xml.XmlSlurper

// Step 1: Read data/deliveries.csv; compare split(',', -1) field counts with
//         CsvLineParser.parse(line).size(); build maps from the header with transpose()
//         and print id, sku, quantity and notes
// TODO

// Step 2: For each product in data/catalogue.xml print the barcode and whether
//         Ean13.isValid(code) is true; for an invalid one show Ean13.checkDigit(first 12 digits)
// TODO

// Step 3: Create a StockRecord for each priced product with the map constructor
//         (sku, quantity, unitPrice, active); print the inactive skus and the total value()
//         of active records
// TODO

// Step 4: Call StockRecord.parse on 'P-200;5;1.50' and 'P-201;five;1.50', catching
//         java.text.ParseException (a checked Java exception)
// TODO

println 'Starter file: complete the TODO steps, then run again.'
