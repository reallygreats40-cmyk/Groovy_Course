// S103_LoggingAndInspection.groovy
// Looking inside a running program: println with inspect(), and proper logging with @Log.
import groovy.util.logging.Log
import java.util.logging.Level
import java.util.logging.Logger
import java.util.logging.LogRecord
import java.util.logging.StreamHandler
import java.util.logging.SimpleFormatter

// 1. inspect() shows a value as Groovy code, so types and quotes are visible
def row = [station: 'ST01', temp: '8.5', humidity: null]
println "println : ${row}"
println "inspect : ${row.inspect()}"
println "classes : ${row.collectEntries { k, v -> [k, v?.getClass()?.simpleName] }}"

// 2. @Log adds a java.util.logging Logger called 'log' to the class
@Log
class ReadingLoader {
    List<Map> load(List<String> lines) {
        log.info "loading ${lines.size()} lines"
        def rows = []
        lines.eachWithIndex { line, i ->
            def f = line.split(',', -1)
            if (!f[2]) { log.warning "line ${i + 1}: no temperature, skipped"; return }
            log.fine "line ${i + 1}: ${f as List}"                 // detail, hidden at INFO level
            rows << [station: f[0], temp: f[2].toBigDecimal()]
        }
        log.info "loaded ${rows.size()} rows"
        rows
    }
}

// 3. Configure the output: one short line per message, and choose the level
System.setProperty('java.util.logging.SimpleFormatter.format', '%4$-7s %5$s%n')
def root = Logger.getLogger('')
root.handlers.each { root.removeHandler(it) }
def handler = new StreamHandler(System.out, new SimpleFormatter()) {
    void publish(LogRecord r) { super.publish(r); flush() }       // write each message at once
}
handler.level = Level.ALL
root.addHandler(handler)

def lines = ['ST01,2026-11-01,8.5', 'ST02,2026-11-02,', 'ST03,2026-11-01,-2.4']
Logger.getLogger('ReadingLoader').level = Level.INFO
new ReadingLoader().load(lines)
println '--- with level FINE (more detail)'
Logger.getLogger('ReadingLoader').level = Level.FINE
new ReadingLoader().load(lines)
