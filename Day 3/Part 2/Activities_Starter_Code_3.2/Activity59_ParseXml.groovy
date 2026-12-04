// Activity59_ParseXml.groovy
// Activity 59: Read the product catalogue from XML with XmlSlurper and GPath.
import groovy.xml.XmlSlurper

// Step 1: Parse data/catalogue.xml; print the currency and updated attributes (@)
//         and the number of <product> elements
// TODO

// Step 2: For each product print sku, category, name, price (or 'no price' when the
//         <price> element is missing: p.price.text() is empty), stock, supplier ref,
//         and DISCONTINUED when @discontinued == 'true'
// TODO

// Step 3: Print the skus with no price (isEmpty()), discontinued, and out of stock
// TODO

// Step 4: For priced, active products, print stock value (price x stock) by category
// TODO

// Step 5: Use cat.'**' to find every <supplier> element and print the unique refs;
//         then print the names of the products supplied by S02
// TODO
