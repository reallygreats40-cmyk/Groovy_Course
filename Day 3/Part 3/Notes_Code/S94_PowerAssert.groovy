// S94_PowerAssert.groovy
// assert checks that a condition is true. When it is false, Groovy's "power assert"
// prints the value of every part of the expression, so you can see WHY it failed.

def readings = [8.5, 7.1, 9.0, 6.4]

// 1. Passing assertions print nothing
assert readings.size() == 4
assert readings.every { it > 0 }
assert readings.max() == 9.0

// 2. A failing assertion throws an AssertionError (a PowerAssertionError)
try {
    assert readings.sum() / readings.size() > 8
} catch (AssertionError e) {
    println e.message
}

// 3. An optional message after a colon explains the rule that was broken
try {
    def humidity = 104
    assert humidity in 0..100 : "humidity must be a percentage, got ${humidity}"
} catch (AssertionError e) {
    println e.message.readLines()[0]
}

// 4. In Groovy, assert is ALWAYS active (in Java it is off unless the JVM uses -ea)
def enabled = false
try { assert false } catch (AssertionError ignored) { enabled = true }
println "assert is enabled: ${enabled}"
