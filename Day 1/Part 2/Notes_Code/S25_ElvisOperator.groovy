// S25_ElvisOperator.groovy
// a ?: b  gives a if a is "true" (Groovy truth), otherwise b.
// It is the standard way to supply a DEFAULT for missing data.

def region = null
println region ?: 'Unknown'                  // Unknown
region = ''
println region ?: 'Unknown'                  // Unknown: blank counts as missing
region = 'North'
println region ?: 'Unknown'                  // North

// Combine with ?. and trim(): missing OR blank OR spaces -> default
def raw = '   '
def cleaned = raw?.trim() ?: 'Unknown'
println "cleaned = ${cleaned}"

// Elvis assignment (Groovy 3+): assign a default only if currently falsy
def currency = null
currency ?= 'GBP'
println "currency = ${currency}"

// Pitfall: 0 is falsy, so a real quantity of 0 would be replaced
def quantity = 0
println "with ?: -> ${quantity ?: 1}"                       // 1 (wrong!)
println "explicit -> ${quantity != null ? quantity : 1}"    // 0 (kept)
