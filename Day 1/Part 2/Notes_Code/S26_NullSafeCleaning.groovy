// S26_NullSafeCleaning.groovy
// Putting it together: missing columns become null, then ?. and ?:
// clean each field and supply defaults without any NullPointerException.

def lines = ['C001,  acme LTD ,ACCOUNTS@ACME.EXAMPLE,north,5000',
             'C002,Brightside Co,,,2500.00',
             'C006,,orders@nobody.example']                // short row

for (line in lines) {
    def f = line.split(',', -1)
    // A column that is not present becomes null
    def name   = f.size() > 1 ? f[1] : null
    def email  = f.size() > 2 ? f[2] : null
    def region = f.size() > 3 ? f[3] : null
    def limit  = f.size() > 4 ? f[4] : null

    // Clean null-safely, then default anything missing or blank
    def nameOut   = name?.tokenize(' ')?.join(' ') ?: '(no name)'
    def emailOut  = email?.trim()?.toLowerCase() ?: 'no-email'
    def regionOut = region?.trim()?.toLowerCase()?.capitalize() ?: 'Unknown'
    def limitOut  = limit?.trim()?.isBigDecimal() ? limit.trim().toBigDecimal() : 0

    println "${f[0]} | ${nameOut.padRight(13)} | ${emailOut.padRight(22)} | " +
            "${regionOut.padRight(7)} | ${limitOut}"
}
