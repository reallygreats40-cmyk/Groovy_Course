// S65_ExceptionPitfalls.groovy
// Common mistakes with exceptions, and what to do instead.

// 1. Swallowing an exception hides the problem completely
def total = 0
for (q in ['4', 'x', '6']) {
    try { total += q.toInteger() } catch (Exception e) { }   // BAD: silent
}
println "total ${total} - but which rows were skipped, and why?"

// 2. Prefer a check over an exception when bad data is EXPECTED
def checked = ['4', 'x', '6'].findAll { it.isInteger() }*.toInteger()
println "checked first: ${checked}"

// 3. Catching Exception also catches programming errors you did not expect
try {
    def rows = null
    rows.size()                                   // a bug, not bad data
} catch (Exception e) {
    println "caught ${e.class.simpleName} - a bug hidden as a data problem"
}

// 4. assert throws an Error, NOT an Exception, so catch (Exception) misses it
try {
    try {
        assert total > 100 : 'total too small'
    } catch (Exception e) {
        println 'never printed'
    }
} catch (AssertionError e) {
    println "AssertionError: ${e.message.readLines()[0]}"
}

// 5. An exception thrown inside a closure leaves the whole each { } loop
try {
    ['1', 'two', '3'].each { println "item ${it.toInteger()}" }
} catch (NumberFormatException e) {
    println "each stopped at 'two'; item 3 was never processed"
}
