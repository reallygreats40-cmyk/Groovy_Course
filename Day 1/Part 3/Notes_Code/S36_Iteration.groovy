// S36_Iteration.groovy
// Ways to visit every element of a collection.

def categories = ['Hardware', 'Software', 'Services']

// for-in over a list
for (c in categories) println "category: ${c}"

// for-in over indexes when the position matters
for (i in 0..<categories.size()) println "${i + 1}. ${categories[i]}"

// for-in over a map gives entries with .key and .value
def totals = [Hardware: 2515.50, Software: 229.93, Services: 420.00]
for (e in totals) println "${e.key.padRight(9)} ${e.value}"

// each and eachWithIndex take a closure { ... } (closures are covered on Day 2)
categories.each { println "each: ${it}" }
categories.eachWithIndex { c, i -> println "eachWithIndex: ${i} ${c}" }

// Building a new collection inside a loop
def upper = []
for (c in categories) upper << c.toUpperCase()
println upper
