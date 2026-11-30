// Activity13_StringValidation.groovy
// Activity 13: Validate and normalise fields with string methods
// (no regular expressions).

def records = new File('data/customers.csv').readLines().drop(1)

// Step 1: Character sets for checking single characters with contains()
def letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
def digits  = '0123456789'

def validEmails = 0, validPhones = 0, validPostcodes = 0
for (record in records) {
    def f = record.split(',', -1)

    // Step 2: The id (f[0]) must be C followed by a three-digit number
    // TODO: size() == 4, startsWith('C') and drop(1).isInteger()


    // Step 3: The email (f[2], trimmed, lower case) needs exactly one @
    //         (not first) and a domain that contains a dot
    // TODO: indexOf('@'), lastIndexOf('@'), substring(at + 1), contains('.'),
    //       startsWith('.') and endsWith('.')


    // Step 4: Clean the phone (f[3]): remove ' ', '-', '(' and ')' with replace();
    //         valid if 11 characters, starts with '0' and isLong()
    // TODO


    // Step 5: Normalise the postcode (f[4]): upper case, remove spaces, and if it
    //         has at least 5 characters rebuild it as pc[0..-4] + ' ' + pc[-3..-1];
    //         then check its shape with letters.contains(...) and digits.contains(...)
    // TODO


    // TODO: update the three counters and print one line per customer

}

// Summary counts
// TODO

