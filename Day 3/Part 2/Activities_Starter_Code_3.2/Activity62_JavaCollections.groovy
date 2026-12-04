// Activity62_JavaCollections.groovy
// Activity 62: Use Java collections, streams and java.nio.file on the order data.
import groovy.json.JsonSlurper
import java.nio.file.Files
import java.nio.file.Path
import java.util.function.Function
import java.util.stream.Collectors

def orders = new JsonSlurper().parse(new File('data/orders.json')).orders.findAll { it.status != 'cancelled' }

// Step 1: Flatten the orders into a list of line maps [order, customer, sku, qty (int), price]
//         with collectMany; print the count and the class of the list
// TODO

// Step 2: Total revenue per customer in a TreeMap<String, BigDecimal>, using the Java
//         method Map.merge(key, value, { a, b -> a + b })
// TODO

// Step 3: With lines.stream(): units per sku using Collectors.groupingBy and
//         Collectors.summingInt (closures cast 'as Function' / 'as ToIntFunction'),
//         and the three largest lines (Comparator.comparing(...).reversed(), limit(3))
// TODO

// Step 4: Compute units per sku again with groupBy/collectEntries and compare
// TODO

// Step 5: Make a sorted String[] of the unique skus, print it with Arrays.toString and
//         use Arrays.binarySearch; write output/revenue.csv with Files.write and report its size
// TODO
