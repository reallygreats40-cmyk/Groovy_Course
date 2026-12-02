// S49_MoreCollectionTools.groovy
// Further closure-based tools that are useful in pipelines.

def readings = [3, 5, 8, 0, 6, 9]

println readings.takeWhile { it > 0 }        // up to the first 0: [3, 5, 8]
println readings.dropWhile { it > 0 }        // from the first 0: [0, 6, 9]

// collate: split into batches, e.g. for database inserts of 4 rows at a time
def ids = (1001..1010).toList()
println ids.collate(4)                       // three batches: 4, 4 and 2 ids

// each is for side effects and returns the ORIGINAL list;
// collect returns the NEW values. Do not use each to build results.
def r1 = ['a', 'b'].each { it.toUpperCase() }
def r2 = ['a', 'b'].collect { it.toUpperCase() }
println "each -> ${r1}, collect -> ${r2}"

// findResult: the first non-null result of a closure
def codes = ['n/a', 'X12', 'A07']
println codes.findResult { it ==~ /[A-Z]\d{2}/ ? "first code: ${it}" : null }

// Chained steps read best one per line, each named by what it does
def cleaned = ['  north', 'SOUTH ', '', 'east']
    .collect { it.trim() }
    .findAll { it }                          // drop blanks (Groovy truth)
    .collect { it.toLowerCase().capitalize() }
    .sort()
println cleaned                              // [East, North, South]
