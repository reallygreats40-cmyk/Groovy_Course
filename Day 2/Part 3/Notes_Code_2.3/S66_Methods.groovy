// S66_Methods.groovy
// Defining methods: parameters, return values, defaults, named and variable arguments.
import java.math.RoundingMode

// Typed parameters and return type; the last expression is returned
BigDecimal lineTotal(int quantity, BigDecimal unitPrice) {
    quantity * unitPrice
}

// Default parameter values
BigDecimal withVat(BigDecimal net, BigDecimal rate = 0.20) {
    (net * (1 + rate)).setScale(2, RoundingMode.HALF_UP)
}

// Named arguments arrive as a Map in the FIRST parameter
String label(Map options, String text) {
    def width = options.width ?: 10
    def fill  = options.fill ?: ' '
    options.align == 'right' ? text.padLeft(width, fill) : text.padRight(width, fill)
}

// Variable number of arguments
BigDecimal totalOf(BigDecimal... amounts) {
    amounts.sum() ?: 0.00
}

// Returning several values: return a Map (or a List)
Map stats(List<BigDecimal> values) {
    [count: values.size(), total: values.sum(), max: values.max()]
}

println lineTotal(4, 2.50)
println "${withVat(59.97)}  ${withVat(59.97, 0.05)}"
println "[${label('North', width: 8)}] [${label('42.50', width: 8, align: 'right', fill: '.')}]"
println "${totalOf(10.00, 19.99, 25.00)}  ${totalOf()}"
def s = stats([10.00, 19.99, 25.00])
println "count ${s.count}, total ${s.total}, max ${s.max}"
