// Solution42_FinallyAndResources.groovy
// Activity 42: Use finally for reporting, and with... methods for safe file handling.

// Step 1: Read the file with withReader, counting lines; the reader is closed automatically
def lines = []
new File('data/payments.csv').withReader { reader ->
    String line
    while ((line = reader.readLine()) != null) lines << line
}
println "read ${lines.size()} lines"

// Step 2: Process each row in try / catch / finally; finally always updates the counter
def checked = 0, total = 0.00
for (line in lines.drop(1)) {
    def f = line.split(',', -1)
    try {
        def amount = new BigDecimal(f[3])
        if (amount < 0) throw new IllegalArgumentException("negative amount ${amount}")
        total += amount
    } catch (IllegalArgumentException e) {      // also catches NumberFormatException, a subtype
        println "${f[0]} skipped: ${e.message}"
    } finally {
        checked++
    }
}
println "checked ${checked} rows, total of valid amounts ${total}"

// Step 3: Write a file with withWriter; the writer is flushed and closed for you
def out = new File('output/amount_check.txt')
out.parentFile.mkdirs()
out.withWriter { w ->
    w.writeLine "rows checked: ${checked}"
    w.writeLine "valid total : ${total}"
}
println "wrote ${out.path}: ${out.readLines()}"

// Step 4: finally runs even when the method returns early from the try block
String firstPayer(List<String> rows) {
    try {
        return rows[1].split(',')[2]
    } finally {
        println "firstPayer() finished"
    }
}
println "first payer: ${firstPayer(lines)}"

// Step 5: try-with-resources: the reader is closed when the block ends
try (def reader = new File('data/fx_rates.csv').newReader()) {
    println "rates header: ${reader.readLine()}"
}
