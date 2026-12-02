// S61_Finally.groovy
// finally runs whether or not an exception happened: use it to clean up
// and to report. Groovy's with... methods close files for you.

def processed = 0, failed = 0
def amounts = ['10.00', 'oops', '25.50']
for (a in amounts) {
    try {
        def value = a.toBigDecimal()
        processed++
    } catch (NumberFormatException e) {
        failed++
    } finally {
        println "checked '${a}' (processed ${processed}, failed ${failed})"   // always runs
    }
}

// finally runs even when the try block returns
String describe(String s) {
    try {
        return "length ${s.length()}"
    } finally {
        println "  describe('${s}') finished"
    }
}
println describe('North')

// Resources: withReader / withWriter close the file even if an exception occurs
def lineCount = 0
new File('data/sales.csv').withReader { reader ->
    while (reader.readLine() != null) lineCount++
}
println "lines read: ${lineCount}"

// try-with-resources (Groovy 3+), the Java-style equivalent
try (def reader = new File('data/sales.csv').newReader()) {
    println "first line: ${reader.readLine()}"
}
