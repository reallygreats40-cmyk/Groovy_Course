// Solution04_FileProfile.groovy
// Activity 4: Profile a data file before processing it.

def file = new File('data/orders.csv')

// Step 1: Stop with a clear message if the file is missing
if (!file.exists()) {
    System.err.println "ERROR: ${file} not found"
    System.exit(1)
}

// Step 2: Read all lines and separate the header from the records
def lines   = file.readLines()
def header  = lines[0].split(',')
def records = lines.drop(1)

// Step 3: Report the column count and the column names
println "Columns (${header.length}): ${header.join(' | ')}"
println "Records : ${records.size()}"

// Step 4: Count blank fields and rows with the wrong number of columns
def blankFields = 0
def badRows = 0
for (record in records) {
    def fields = record.split(',', -1)
    if (fields.length != header.length) {
        badRows++
        System.err.println "WARN: ${fields.length} columns in: ${record}"
    }
    for (field in fields) {
        if (field.trim().isEmpty()) blankFields++
    }
}

// Step 5: Print the summary
println "Blank fields      : ${blankFields}"
println "Wrong column count: ${badRows}"
