// S39_ClosureSyntax.groovy
// A closure is a block of code you can store in a variable, pass around
// and call later. Syntax: { parameters -> statements }

def greet = { name -> "Hello, ${name}" }        // one explicit parameter
println greet('Acme Ltd')                        // call like a method
println greet.call('Brightside Co')              // or with call()

def doubleIt = { it * 2 }                       // 'it' = the single implicit parameter
println doubleIt(21)

def lineTotal = { qty, price -> qty * price }   // two parameters
println lineTotal(4, 2.50)

def today = { -> java.time.LocalDate.of(2026, 11, 10) }    // no parameters at all
println today()

// The value of the last expression is returned (return is optional)
def band = { amount ->
    if (amount >= 100) 'large'
    else 'small'
}
println "${band(250)} ${band(15)}"

// A closure is an object of class groovy.lang.Closure
println lineTotal.getClass().superclass.name                   // groovy.lang.Closure
println "parameters: ${lineTotal.maximumNumberOfParameters}"
