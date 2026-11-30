// S04_FirstDataScript.groovy
// A complete data script: read a CSV file and report each record.
// Run with the project folder as the working directory (Eclipse default).

def file = new File('data/sales.csv')
def lines = file.readLines()               // GDK: whole file as a List<String>

println "File    : ${file.name}"
println "Header  : ${lines[0]}"
println "Records : ${lines.size() - 1}"

for (line in lines.drop(1)) {              // skip the header row
    def parts = line.split(',', -1)        // -1 keeps empty trailing fields
    println "Order ${parts[0]} | ${parts[2].padRight(5)} | qty '${parts[4]}'"
}
