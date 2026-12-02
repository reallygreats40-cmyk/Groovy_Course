// Activity54_Interfaces.groovy
// Activity 54: Several report formats behind one interface.

// Step 1: interface StockReport with String render(List<Map> rows)
//         and a default method String title() returning 'Stock report'
interface StockReport {
    // TODO
}

// Step 2: Three implementations:
//   PlainStockReport: aligned text lines
//   CsvStockReport: header 'sku,name,quantity' plus rows; overrides title()
//   HtmlStockReport: <table> with one <tr> per row
// TODO


// Step 3: void publish(StockReport report, List<Map> rows): print the title and the rendering
// TODO


// Step 4: Load items as maps [sku:, name:, quantity:], keep quantity < 20, and publish
//         the first three with each implementation
// TODO


// Step 5: Implement StockReport with a closure:
//         StockReport countOnly = { List<Map> r -> "...".toString() }
//         publish it, and check countOnly instanceof StockReport
// TODO

println 'Starter file: complete the TODO steps, then run again.'
