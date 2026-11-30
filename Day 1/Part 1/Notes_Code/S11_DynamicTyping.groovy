// S11_DynamicTyping.groovy
// With def, the TYPE belongs to the value, not the variable,
// and method calls are resolved at run time ("duck typing").

def cell = '42'                         // starts as a String
println "${cell} -> ${cell.class.simpleName}"
cell = cell.toInteger()                 // now an Integer
println "${cell} -> ${cell.class.simpleName}"
cell = cell * 1.5                       // Integer * BigDecimal = BigDecimal
println "${cell} -> ${cell.class.simpleName}"

// size() works on any value that has a size() method
def text   = 'Widget'
def fields = ['1001', 'North', 'Widget']
println "size of text   : ${text.size()}"
println "size of fields : ${fields.size()}"

// instanceof checks the run-time type before acting on a value
def values = ['17', 17, 17.5, null]
for (v in values) {
    def kind = v instanceof Number ? 'number' : v instanceof String ? 'text' : 'missing'
    println "${v} is ${kind}"
}
