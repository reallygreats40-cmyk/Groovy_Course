// S10_BindingVsLocal.groovy
// In a script, a variable WITHOUT def/type goes into the script 'binding'
// and is visible everywhere in the script, including inside methods.

total = 0                     // binding variable (no def)
def rowCount = 3              // local variable (def)

void addToTotal(BigDecimal amount) {
    total += amount           // works: binding variables are visible here
    // rowCount++             // would fail: local variables are not
}

addToTotal(10.00)
addToTotal(19.99)
println "total    = ${total}"
println "rowCount = ${rowCount}"
println "binding  = ${binding.variables.keySet()}"

// Good practice in data scripts: use def (or a type) for every variable,
// and pass values into methods as parameters instead of sharing globals.
