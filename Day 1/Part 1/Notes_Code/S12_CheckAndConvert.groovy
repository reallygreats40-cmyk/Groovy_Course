// S12_CheckAndConvert.groovy
// Everything read from a file arrives as text. Check before converting.

def raw = ['42', ' 7 ', '3.75', 'ten', '', '1e3']

for (value in raw) {
    def v = value.trim()                       // remove stray spaces first
    def report = "'${value}'".padRight(8)
    if (v.isInteger()) {
        report += "integer  -> ${v.toInteger() + 1}"
    } else if (v.isBigDecimal()) {
        report += "decimal  -> ${v.toBigDecimal() * 2}"
    } else if (v.isEmpty()) {
        report += 'blank    -> missing value'
    } else {
        report += 'text     -> cannot convert'
    }
    println report
}

// Other conversions you will use in data scripts
println '12'   as Integer               // 12
println '2.50' as BigDecimal            // 2.50
println 42     as String                // '42'
println 'true'.toBoolean()              // true
