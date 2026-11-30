// S20_StringMatching.groovy
// Checking, finding and extracting parts of text with string methods
// (no regular expressions).

def letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'

// Checking the shape of a value: a letter followed by a three-digit number
def id = 'A101'
println id.size() == 4 && letters.contains(id[0]) && id.drop(1).isInteger()     // true
def bad = 'A1O1'
println bad.size() == 4 && letters.contains(bad[0]) && bad.drop(1).isInteger()  // false (letter O)

// Searching inside text
def text = 'Invoices INV-2026-0042 and INV-2026-0107 are overdue'
println "Mentions overdue? ${text.contains('overdue')}"
println "Invoice numbers found: ${text.count('INV-')}"

// Extracting: find the position with indexOf, then take a slice
def start   = text.indexOf('INV-')                     // -1 if not found
def invoice = text.substring(start, start + 13)        // INV-2026-0042
def (prefix, year, number) = invoice.split('-')
println "First: ${invoice}, year ${year}, number ${number}"
def next = text.indexOf('INV-', start + 1)             // search again further on
println "Second: ${text.substring(next, next + 13)}"

// Normalising: a UK postcode such as 'sw1a1aa' becomes 'SW1A 1AA'
def pc = 'sw1a1aa'.toUpperCase().replace(' ', '')
pc = pc[0..-4] + ' ' + pc[-3..-1]
println "Postcode: ${pc}"
