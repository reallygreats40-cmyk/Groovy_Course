// S06_ArgsAndDefaults.groovy
// Scripts receive command-line arguments in the built-in 'args' array.
// Eclipse: Run > Run Configurations > Arguments > Program arguments
// Terminal: groovy S06_ArgsAndDefaults.groovy data/sales.csv 3

println "Arguments received: ${args.length} ${args}"

// Use a default when an argument is not supplied
def inputPath = args.length > 0 ? args[0] : 'data/sales.csv'
def minQty    = args.length > 1 ? args[1].toInteger() : 1

println "Input file   : ${inputPath}"
println "Min quantity : ${minQty}"

def rows = new File(inputPath).readLines().drop(1)
def kept = 0
for (row in rows) {
    def qty = row.split(',', -1)[4]
    if (qty.isInteger() && qty.toInteger() >= minQty) kept++
}
println "Rows with quantity >= ${minQty}: ${kept} of ${rows.size()}"
