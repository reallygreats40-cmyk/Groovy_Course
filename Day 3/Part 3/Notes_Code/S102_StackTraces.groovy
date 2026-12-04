// S102_StackTraces.groovy
// A stack trace lists the method calls that were active when the exception happened.
// Read it from the TOP: the first line from YOUR file is usually where to look.
import org.codehaus.groovy.runtime.StackTraceUtils

BigDecimal toTemp(String text) { text.toBigDecimal() }                 // line 6
Map parseRow(String line) {
    def f = line.split(',', -1)
    [station: f[0], temp: toTemp(f[2])]                                // line 9
}
List<Map> load(List<String> lines) { lines.collect { parseRow(it) } }   // line 11

def lines = ['ST01,2026-11-01,8.5', 'ST02,2026-11-02,n/a']
try {
    load(lines)                                                         // line 15
} catch (NumberFormatException e) {
    println "${e.getClass().name}: ${e.message}"
    // The full trace has many lines from Groovy's own classes; sanitize removes them
    int before = e.stackTrace.size()
    StackTraceUtils.sanitize(e)
    e.stackTrace.findAll { it.fileName == 'S102_StackTraces.groovy' }.each {
        println "    at ${it.methodName}  (line ${it.lineNumber})"
    }
    println "frames in the trace: ${before} before sanitize, ${e.stackTrace.size()} after"
}

// Wrapping keeps the original cause and adds context: which row failed
try {
    lines.eachWithIndex { l, i ->
        try { parseRow(l) }
        catch (NumberFormatException e) {
            throw new IllegalStateException("row ${i + 1} ('${l}'): ${e.message}", e)
        }
    }
} catch (IllegalStateException e) {
    println "${e.message}"
    println "caused by: ${e.cause.getClass().simpleName}"
}
