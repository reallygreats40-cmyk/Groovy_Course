// S40_ClosureParameters.groovy
// Typed parameters, default values, currying and composition.
import java.math.RoundingMode

// Typed parameters document intent and convert where possible
def vat = { BigDecimal net, BigDecimal rate = 0.20 ->
    (net * rate).setScale(2, RoundingMode.HALF_UP)
}
println "VAT at default rate : ${vat(59.97)}"
println "VAT at 5%           : ${vat(59.97, 0.05)}"

// curry() fixes the FIRST parameter(s) and returns a new closure
def inRange = { min, max, value -> value >= min && value <= max }
def validQuantity = inRange.curry(1, 1000)           // min=1, max=1000
def validMonth    = inRange.curry(1, 12)
println "qty 0 ok? ${validQuantity(0)}   qty 25 ok? ${validQuantity(25)}"
println "month 13 ok? ${validMonth(13)}"

// rcurry() fixes the LAST parameter(s)
def roundTo = { BigDecimal value, int places -> value.setScale(places, RoundingMode.HALF_UP) }
def roundTo2 = roundTo.rcurry(2)
println "rounded: ${roundTo2(3.14159)}"

// >> composes closures: the output of the left one feeds the right one
def trim     = { String s -> s.trim() }
def collapse = { String s -> s.replaceAll(/\s+/, ' ') }
def title    = { String s -> s.toLowerCase().split(' ')*.capitalize().join(' ') }
def cleanName = trim >> collapse >> title
println "'${cleanName('   corner    SHOP ltd ')}'"
