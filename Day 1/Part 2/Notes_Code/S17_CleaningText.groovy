// S17_CleaningText.groovy
// Common clean-up steps for text fields read from files.

def raw = '   corner    SHOP ltd  '

def trimmed   = raw.trim()                         // remove outer spaces
def single    = trimmed.tokenize(' ').join(' ')   // collapse inner spaces
def lower     = single.toLowerCase()
def titleCase = lower.split(' ')*.capitalize().join(' ')   // *. applies to each word
println "[${raw}]"
println "[${trimmed}] -> [${single}] -> [${titleCase}]"

// Testing content
def email = 'Sales@Delta.example'
println email.contains('@')                        // true
println email.toLowerCase().endsWith('.example')   // true
println email.startsWith('sales')                  // false: case matters
println email.equalsIgnoreCase('sales@delta.example')  // true

// Replacing and removing characters
def phone = '(01632) 960-456'
println phone.replace('-', ' ')                    // literal replacement
println phone.replace('(', '').replace(')', '')
             .replace('-', '').replace(' ', '')   // digits only
println 'GB-' + 'ab1 2cd'.toUpperCase()
