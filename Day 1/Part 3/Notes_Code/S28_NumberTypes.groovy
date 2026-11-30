// S28_NumberTypes.groovy
// Number types you will meet in data, and how to convert between them.

def values = [42, 3_000_000_000, 123456789012345678901234567890, 19.99, 19.99d]
for (v in values) println "${v.toString().padRight(32)} ${v.class.simpleName}"

// Converting text from a file into the type you need
println '42'.toInteger() + 1          // Integer arithmetic: 43
println '3000000000'.toLong()         // too big for Integer, fine as Long
println '0.10'.toBigDecimal() * 3     // exact: 0.30
println '0.10'.toDouble() * 3         // approximate: 0.30000000000000004

// Converting between number types
def price = 19.99
println price as Integer               // 19 (decimal part dropped)
println price.toInteger()              // 19
println Math.round(price)              // 20 (nearest whole number, a Long)

// Pitfall: Integer arithmetic can overflow and wrap round
println Integer.MAX_VALUE + 1          // -2147483648 (wrong!)
println Integer.MAX_VALUE + 1L         // 2147483648 (Long arithmetic)
