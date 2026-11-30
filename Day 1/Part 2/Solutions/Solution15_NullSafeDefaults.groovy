// Solution15_NullSafeDefaults.groovy
// Activity 15: Handle missing values with ?. and ?: and count the defaults.

def rows = ['C002,Brightside Co,,(01632) 960 456,SW1A 1AA,,2500.00',
            'C006,,orders@nobody.example,01632960111',          // short row
            'C008']                                              // id only

def defaultsUsed = 0
for (row in rows) {
    def f = row.split(',', -1)

    // Step 1: Read each column, or null if the row is too short
    def name   = f.size() > 1 ? f[1] : null
    def email  = f.size() > 2 ? f[2] : null
    def region = f.size() > 5 ? f[5] : null
    def limit  = f.size() > 6 ? f[6] : null

    // Step 2: Clean each value with ?. so that null never causes an exception
    def cleanName   = name?.trim()
    def cleanEmail  = email?.trim()?.toLowerCase()
    def cleanRegion = region?.trim()?.capitalize()

    // Step 3: Supply defaults with ?: and count how many were needed
    def nameOut   = cleanName   ?: '(no name)'
    def emailOut  = cleanEmail  ?: 'no-email'
    def regionOut = cleanRegion ?: 'Unknown'
    if (!cleanName)   defaultsUsed++
    if (!cleanEmail)  defaultsUsed++
    if (!cleanRegion) defaultsUsed++

    // Step 4: Convert the limit only if it is present and numeric; default 0
    def limitOut = limit?.trim()?.isBigDecimal() ? limit.trim().toBigDecimal() : 0

    // Step 5: Print the cleaned record
    println "${f[0]} | ${nameOut} | ${emailOut} | ${regionOut} | ${limitOut}"
}
println "Defaults applied: ${defaultsUsed}"
