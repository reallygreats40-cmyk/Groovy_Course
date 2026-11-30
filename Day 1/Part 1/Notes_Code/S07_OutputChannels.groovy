// S07_OutputChannels.groovy
// Pipeline-friendly output: data to a file, progress to stdout,
// problems to stderr, and an exit code that tells the caller what happened.

def input  = new File('data/sales.csv')
def output = new File('output/valid_sales.csv')

if (!input.exists()) {
    System.err.println "ERROR: ${input} not found"
    System.exit(1)                          // non-zero exit = failure
}

output.parentFile.mkdirs()                  // create output/ if missing
def lines = input.readLines()
output.text = lines[0] + '\n'               // write the header row
def written = 0
for (line in lines.drop(1)) {
    if (line.split(',', -1)[4].isEmpty()) {
        System.err.println "WARN: skipped (no quantity): ${line}"
    } else {
        output << line + '\n'               // append one record
        written++
    }
}
println "Wrote ${written} records to ${output.path}"
