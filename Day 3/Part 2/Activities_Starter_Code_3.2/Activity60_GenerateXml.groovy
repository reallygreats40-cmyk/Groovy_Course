// Activity60_GenerateXml.groovy
// Activity 60: Write a reorder request with MarkupBuilder, and update the catalogue with XmlParser.
import groovy.xml.MarkupBuilder
import groovy.xml.XmlNodePrinter
import groovy.xml.XmlParser
import groovy.xml.XmlSlurper

def cat = new XmlSlurper().parse(new File('data/catalogue.xml'))

// Step 1: Make a list of maps for active products with stock below 15:
//         [sku, name, stock, supplier, price (null when missing)]
// TODO

// Step 2: With MarkupBuilder write <reorder date='2026-11-10' items='n'> containing one
//         <supplier ref='..'> per supplier and, inside it, one <item sku='..'> per product
//         with <name>, <quantity> (30 - stock) and <estimatedCost> (only when priced).
//         Save to output/reorder.xml and print it.
// TODO

// Step 3: Parse the catalogue again with XmlParser (nodes can be changed):
//         raise Tea prices by 5% (2 decimal places), add <price status='estimate'>2.95</price>
//         where the price is missing, and remove discontinued products (root.remove(node))
// TODO

// Step 4: Print the changed tree with XmlNodePrinter (preserveWhitespace = true)
//         to output/catalogue_updated.xml
// TODO

// Step 5: Read the new file with XmlSlurper and print the product count and the Tea prices
// TODO
