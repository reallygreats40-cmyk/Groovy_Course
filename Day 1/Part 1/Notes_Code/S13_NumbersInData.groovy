// S13_NumbersInData.groovy
// Groovy picks number types that are safe for data and money.

println 42.class.simpleName              // Integer
println 3_000_000_000.class.simpleName   // Long (too big for Integer)
println 19.99.class.simpleName           // BigDecimal (exact decimal)
println 19.99d.class.simpleName          // Double (only with suffix d)

// Exact decimal arithmetic by default
println 0.1 + 0.2 == 0.3                 // true  (BigDecimal)
println 0.1d + 0.2d == 0.3d              // false (binary floating point)

// Division of integers gives an exact decimal, not a truncated integer
println 7 / 2                            // 3.5
println 7.intdiv(2)                      // 3   (integer division)
println 7 % 2                            // 1   (remainder)

// Money: multiply, then round once at the end
def unitPrice = 19.99
def quantity  = 3
def net       = unitPrice * quantity
def vat       = (net * 0.20).setScale(2, java.math.RoundingMode.HALF_UP)
println "net=${net} vat=${vat} gross=${net + vat}"
