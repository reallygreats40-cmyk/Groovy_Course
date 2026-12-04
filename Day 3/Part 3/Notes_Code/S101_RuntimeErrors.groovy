// S101_RuntimeErrors.groovy
// Runtime errors happen while the program runs. The exception TYPE tells you what kind
// of mistake it is; the MESSAGE tells you where to look.

def row = [station: 'ST01', temp: '8.5', humidity: null]

def experiments = [
    'misspelt property'     : { def total = 0; totl + 1 },
    'misspelt method'       : { row.station.toUppercase() },
    'null value'            : { row.humidity.toInteger() },
    'text that is no number': { 'n/a'.toBigDecimal() },
    'wrong type'            : { Integer n = 'twelve' },
    'divide by zero'        : { 10.intdiv(0) },
    'array index'           : { def a = [1, 2] as int[]; a[5] },
]

experiments.each { label, code ->
    try {
        code()
        println "${label}: no error"
    } catch (Throwable e) {
        def msg = e.message.readLines()[0]
        def shortMsg = msg.size() > 62 ? msg.take(62) + '...' : msg
        println "${label.padRight(23)} ${e.getClass().simpleName}: ${shortMsg}"
    }
}

// Pitfalls that do NOT raise errors: the code runs, but the result is wrong
println "list index past the end: ${[1, 2][5]}"                        // null, not an exception
println "missing map key        : ${row.tmp}"                          // null: key misspelt
println "text comparison        : ${'10' < '9'}"                       // true: compared as text
println "safe navigation hides  : ${row.humidity?.toInteger()}"        // null travels onwards
