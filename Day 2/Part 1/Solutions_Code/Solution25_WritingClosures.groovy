// Solution25_WritingClosures.groovy
// Activity 25: write and call simple closures (see S39).

// Step 1: a closure with one named parameter
def greet = { name -> "Welcome, ${name}" }
println greet('Echo Traders')                // call like a method
println greet.call('Delta Foods')            // or with call()

// Step 2: a closure that uses the implicit parameter 'it'
def tripleIt = { it * 3 }
println tripleIt(7)

// Step 3: a closure with two parameters
def lineTotal = { qty, price -> qty * price }
println lineTotal(3, 19.99)

// Step 4: the last expression is returned
def orderSize = { qty ->
    if (qty >= 5) 'bulk'
    else 'single'
}
println "${orderSize(10)} ${orderSize(2)}"
