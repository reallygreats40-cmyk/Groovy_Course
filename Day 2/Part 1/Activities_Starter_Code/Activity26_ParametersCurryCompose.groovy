// Activity26_ParametersCurryCompose.groovy
// Activity 26: default parameters, curry and composition (see S40).
// Complete each TODO, remove the // in front of the println lines, then run.
import java.math.RoundingMode

// TODO 1: write a closure called discount with two typed parameters:
//         BigDecimal price, and BigDecimal rate with a default of 0.10.
//         It returns (price * rate).setScale(2, RoundingMode.HALF_UP)

// println "Discount at 10%: ${discount(49.00)}"
// println "Discount at 25%: ${discount(49.00, 0.25)}"

// Provided: true when value is between min and max
def between = { min, max, value -> value >= min && value <= max }

// TODO 2: use between.curry(0.01, 100) to make a closure called validPrice

// println "19.99 valid? ${validPrice(19.99)}"
// println "250 valid? ${validPrice(250)}"

// Provided: three small text-cleaning closures
def trim     = { String s -> s.trim() }
def collapse = { String s -> s.replaceAll(/\s+/, ' ') }
def title    = { String s -> s.toLowerCase().split(' ')*.capitalize().join(' ') }

// TODO 3: compose them with >> into one closure called cleanCustomer
//         (first trim, then collapse, then title)

// println "'${cleanCustomer('  foxglove   &  SONS ')}'"
