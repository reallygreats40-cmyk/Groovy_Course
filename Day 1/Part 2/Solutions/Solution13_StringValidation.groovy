// Solution13_StringValidation.groovy
// Activity 13: Validate and normalise fields with string methods
// (no regular expressions).

def records = new File('data/customers.csv').readLines().drop(1)

// Step 1: Character sets for checking single characters with contains()
def letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
def digits  = '0123456789'

def validEmails = 0, validPhones = 0, validPostcodes = 0
for (record in records) {
    def f = record.split(',', -1)

    // Step 2: The id must be C followed by a three-digit number
    def id   = f[0]
    def idOk = id.size() == 4 && id.startsWith('C') && id.drop(1).isInteger()

    // Step 3: The email needs exactly one @ (not first) and a dot in the domain
    def email   = f[2].trim().toLowerCase()
    def at      = email.indexOf('@')
    def domain  = at > 0 ? email.substring(at + 1) : ''
    def emailOk = at > 0 && at == email.lastIndexOf('@') &&
                  domain.contains('.') && !domain.startsWith('.') &&
                  !domain.endsWith('.') && !email.contains(' ')

    // Step 4: Remove spaces, dashes and brackets from the phone; a UK number
    //         then has 11 digits and starts with 0
    def phone   = f[3].replace(' ', '').replace('-', '')
                      .replace('(', '').replace(')', '')
    def phoneOk = phone.size() == 11 && phone.startsWith('0') && phone.isLong()

    // Step 5: Normalise the postcode (upper case, one space before the last
    //         three characters), then check its shape character by character
    def pc = f[4].toUpperCase().replace(' ', '')
    if (pc.size() >= 5) pc = pc[0..-4] + ' ' + pc[-3..-1]
    def pcOk = pc.size() in 6..8 && pc[-4] == ' ' &&
               letters.contains(pc[0]) &&
               (digits.contains(pc[1]) || digits.contains(pc[2])) &&
               digits.contains(pc[-3]) &&
               letters.contains(pc[-2]) && letters.contains(pc[-1])

    if (emailOk) validEmails++
    if (phoneOk) validPhones++
    if (pcOk)    validPostcodes++

    println "${id} id:${idOk ? 'ok' : 'BAD'} " +
            "email:${(emailOk ? 'ok' : 'BAD').padRight(4)}" +
            "phone:${(phoneOk ? phone : 'BAD').padRight(12)}" +
            "postcode:${pcOk ? pc : 'BAD'}"
}

// Summary counts
println "Valid emails ${validEmails}, phones ${validPhones}, postcodes ${validPostcodes} of ${records.size()}"
