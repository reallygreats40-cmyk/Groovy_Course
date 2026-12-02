// S53_ClosuresAndControlFlow.groovy
// Inside a closure, return / break / continue do NOT behave as in a loop.

def ids = ['1001', 'BAD', '1003']

// return inside each { } only ends THIS call of the closure (like continue)
ids.each { id ->
    if (id == 'BAD') return
    println "each processed ${id}"
}

// break and continue are not allowed inside each { } (compile error).
// To stop early, use a for-in loop, or a method that stops by itself:
def firstBad = ids.find { !(it ==~ /\d{4}/) }          // stops at the first match
println "first bad id: ${firstBad}"
println "any bad? ${ids.any { !(it ==~ /\d{4}/) }}"     // stops as soon as true

// Removing while iterating: a for-in loop that calls remove() fails with
// ConcurrentModificationException. Use removeIf, or build a new list.
def amounts = [10.00, -3.00, 25.00, -1.50]
amounts.removeIf { it < 0 }                              // changes the list in place
println "removeIf : ${amounts}"
def kept = [10.00, -3.00, 25.00].findAll { it >= 0 }    // new list, original unchanged
println "findAll  : ${kept}"
