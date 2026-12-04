// Solution62_JavaCollections.groovy
// Activity 62: Use Java collections, streams and java.nio.file on the order data.
import groovy.json.JsonSlurper
import java.nio.file.Files
import java.nio.file.Path
import java.util.function.Function
import java.util.function.ToIntFunction
import java.util.stream.Collectors

def orders = new JsonSlurper().parse(new File('data/orders.json')).orders.findAll { it.status != 'cancelled' }

// Step 1: Flatten to order lines, converting quantity to int
def lines = orders.collectMany { o -> o.lines.collect { l -> [order: o.id, customer: o.customer.name,
                                       sku: l.sku, qty: l.qty.toString().toInteger(), price: l.price] } }
println "lines: ${lines.size()}, list class: ${lines.getClass().simpleName}"

// Step 2: A TreeMap keeps customers in alphabetical order
def revenue = new TreeMap<String, BigDecimal>()
lines.each { revenue.merge(it.customer, it.qty * it.price, { a, b -> a + b }) }   // Java Map.merge
println "revenue (TreeMap): ${revenue}"

// Step 3: Java streams with closures: units per sku, and the three largest lines
def units = lines.stream().collect(Collectors.groupingBy({ it.sku } as Function,
                                   TreeMap::new, Collectors.summingInt({ it.qty } as ToIntFunction)))
println "units per sku (stream): ${units}"
def biggest = lines.stream()
        .sorted(Comparator.comparing({ it.qty * it.price } as Function).reversed())
        .limit(3).map { "${it.order}/${it.sku}=${it.qty * it.price}" }.collect(Collectors.toList())
println "largest lines: ${biggest}"

// Step 4: The same results with the GDK, for comparison
def gdkUnits = lines.groupBy { it.sku }.collectEntries { k, v -> [k, v.sum { it.qty }] }.sort()
println "units per sku (GDK)   : ${gdkUnits}"

// Step 5: A sorted array of SKUs and a file written with java.nio.file
String[] skus = lines*.sku.unique().sort() as String[]
println "array: ${Arrays.toString(skus)}, binarySearch P-105 -> ${Arrays.binarySearch(skus, 'P-105')}"
def out = Path.of('output', 'revenue.csv')
Files.createDirectories(out.parent)
Files.write(out, ['customer,revenue'] + revenue.collect { k, v -> "${k},${v}".toString() })
println "written ${out}: ${Files.readAllLines(out).size()} lines, ${Files.size(out)} bytes"
