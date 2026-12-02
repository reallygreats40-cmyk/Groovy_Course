// Solution26_ParametersCurryCompose.groovy
// Activity 26: default parameters, curry and composition (see S40).
import java.math.RoundingMode

// Step 1: a typed closure with a default parameter
def discount = { BigDecimal price, BigDecimal rate = 0.10 ->
    (price * rate).setScale(2, RoundingMode.HALF_UP)
}
println "Discount at 10%: ${discount(49.00)}"
println "Discount at 25%: ${discount(49.00, 0.25)}"

// Step 2: curry() fixes the first two parameters
def between = { min, max, value -> value >= min && value <= max }
def validPrice = between.curry(0.01, 100)
println "19.99 valid? ${validPrice(19.99)}"
println "250 valid? ${validPrice(250)}"

// Step 3: compose three closures with >>
def trim     = { String s -> s.trim() }
def collapse = { String s -> s.replaceAll(/\s+/, ' ') }
def title    = { String s -> s.toLowerCase().split(' ')*.capitalize().join(' ') }
def cleanCustomer = trim >> collapse >> title
println "'${cleanCustomer('  foxglove   &  SONS ')}'"
