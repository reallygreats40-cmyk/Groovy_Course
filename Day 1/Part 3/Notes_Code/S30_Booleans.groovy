// S30_Booleans.groovy
// true/false values, flags in data files, and the three-state Boolean.

boolean active = true                 // primitive: only true or false
Boolean verified = null               // wrapper: true, false or null (unknown)
println "active=${active} verified=${verified}"

// Logical operators on booleans, including ^ (exclusive or)
def refunded = false, disputed = true
println "refunded || disputed : ${refunded || disputed}"
println "refunded ^ disputed  : ${refunded ^ disputed}"   // true if exactly one

// String.toBoolean() accepts only 'true', 'y' and '1' (any case, trimmed)
for (flag in ['true', 'Y', '1', 'yes', 'no', '']) {
    println "'${flag}'.toBoolean() -> ${flag.toBoolean()}"
}

// For data files, map the spellings you actually receive, explicitly
def yes = ['y', 'yes', 'true', '1'], no = ['n', 'no', 'false', '0']
for (flag in ['Yes', 'N', '', 'maybe']) {
    def f = flag.trim().toLowerCase()
    Boolean value = f in yes ? true : f in no ? false : null
    println "'${flag}' -> ${value}"
}
