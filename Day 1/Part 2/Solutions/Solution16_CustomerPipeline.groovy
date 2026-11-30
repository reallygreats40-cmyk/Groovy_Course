// Solution16_CustomerPipeline.groovy
// Activity 16: A customer-standardisation pipeline using strings,
// operators, ?. and ?: (no regular expressions).
// Arguments (optional): [inputFile] [outputFolder]

// Step 1: Configuration with Elvis defaults; stop if the input is missing
def inputFile = new File(args.length > 0 ? args[0] : 'data/customers.csv')
def outDir    = new File((args.length > 1 ? args[1] : null) ?: 'output')
if (!inputFile.exists()) {
    System.err.println "ERROR: ${inputFile} not found"
    System.exit(1)
}
outDir.mkdirs()
def csvOut    = new File(outDir, 'clean_customers.csv')
def reportOut = new File(outDir, 'customer_report.txt')

def records = inputFile.readLines().drop(1)
def csv = new StringBuilder('id,name,email,phone,postcode,region,credit_limit\n')
def report = new StringBuilder(' CUSTOMER REPORT '.center(60, '=') + '\n')
def problems = 0
def letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
def digits  = '0123456789'

for (record in records) {
    def f = record.split(',', -1)
    // Step 2: Clean every field null-safely, with defaults
    def name   = f[1]?.toLowerCase()?.tokenize(' ')*.capitalize()?.join(' ') ?: 'Unknown'
    def email  = f[2]?.trim()?.toLowerCase() ?: ''
    def phone  = f[3]?.replace(' ', '')?.replace('-', '')
                     ?.replace('(', '')?.replace(')', '') ?: ''
    def pc     = f[4]?.toUpperCase()?.replace(' ', '') ?: ''
    if (pc.size() >= 5) pc = pc[0..-4] + ' ' + pc[-3..-1]
    def region = f[5]?.trim()?.toLowerCase()?.capitalize() ?: 'Unknown'
    def limit  = f[6]?.trim()?.isBigDecimal() ? f[6].trim().toBigDecimal()
                                              : 0.00     // BigDecimal, for %.2f

    // Step 3: Validate with string methods and collect the issues in one string
    def at      = email.indexOf('@')
    def domain  = at > 0 ? email.substring(at + 1) : ''
    def emailOk = at > 0 && at == email.lastIndexOf('@') && domain.contains('.') &&
                  !domain.startsWith('.') && !domain.endsWith('.')
    def phoneOk = phone.size() == 11 && phone.startsWith('0') && phone.isLong()
    def pcOk    = pc.size() in 6..8 && pc[-4] == ' ' && letters.contains(pc[0]) &&
                  (digits.contains(pc[1]) || digits.contains(pc[2])) &&
                  digits.contains(pc[-3]) && letters.contains(pc[-2]) && letters.contains(pc[-1])
    def issues = ''
    if (name == 'Unknown')                               issues += ' name'
    if (!emailOk)                                        issues += ' email'
    if (!phoneOk)                                        issues += ' phone'
    if (!pcOk)                                           issues += ' postcode'
    if (!(region in ['North', 'South', 'East', 'West'])) issues += ' region'
    def status = issues ? "CHECK:${issues}" : 'OK'          // '' is false
    if (issues) problems++

    // Step 4: Write the cleaned CSV row and a formatted report line
    csv << "${f[0]},${name},${email},${phone},${pc},${region},${limit}\n"
    report << String.format('%-5s %-18s %-8s %9.2f  %s%n',
                            f[0], name.take(18), region, limit, status)
}
report << '=' * 60 << '\n'
csvOut.text = csv.toString()
reportOut.text = report.toString()

// Step 5: Summary on stdout; problems on stderr
print report
println "Wrote ${records.size()} rows to ${csvOut.path} and ${reportOut.path}"
if (problems) System.err.println "WARN: ${problems} of ${records.size()} customers need checking"
