// Activity04_FileProfile.groovy
// Activity 4: Profile a data file before processing it.

def file = new File('data/orders.csv')

// Step 1: Stop with a clear message if the file is missing
// TODO: if the file does not exist, print an ERROR to System.err and System.exit(1)


// Step 2: Read all lines and separate the header from the records
// TODO: def lines = file.readLines()
// TODO: def header = lines[0].split(',')
// TODO: def records = lines.drop(1)


// Step 3: Report the column count and the column names
// TODO: print header.length and header.join(' | '), then records.size()


// Step 4: Count blank fields and rows with the wrong number of columns
def blankFields = 0
def badRows = 0
// TODO: for each record, split with split(',', -1)
// TODO: if fields.length != header.length -> badRows++ and print a WARN to System.err
// TODO: for each field, if field.trim().isEmpty() -> blankFields++


// Step 5: Print the summary
// TODO: print blankFields and badRows

