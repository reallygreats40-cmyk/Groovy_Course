// Solution03_ScriptArgs.groovy
// Activity 3: Make a script configurable with arguments and defaults.
// Example arguments: data/orders.csv 3

// Step 1: Show how many arguments were received
println "Arguments: ${args.length} ${args}"

// Step 2: Read the input path from args[0], defaulting to data/orders.csv
def inputPath = args.length > 0 ? args[0] : 'data/orders.csv'

// Step 3: Read the row limit from args[1], defaulting to 5
def limitText = args.length > 1 ? args[1] : '5'

// Step 4: Reject a limit that is not a whole number; print usage to
//         stderr and stop with exit code 2
if (!limitText.isInteger()) {
    System.err.println "Usage: groovy Solution03_ScriptArgs.groovy [inputFile] [rowLimit]"
    System.err.println "rowLimit must be a whole number, got '${limitText}'"
    System.exit(2)
}
def limit = limitText.toInteger()

// Step 5: Print the first 'limit' data rows (skip the header)
def rows = new File(inputPath).readLines().drop(1)
println "Showing ${Math.min(limit, rows.size())} of ${rows.size()} rows from ${inputPath}"
for (row in rows.take(limit)) {
    println "  ${row}"
}
