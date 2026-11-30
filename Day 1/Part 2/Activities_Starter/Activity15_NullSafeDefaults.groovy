// Activity15_NullSafeDefaults.groovy
// Activity 15: Handle missing values with ?. and ?: and count the defaults.

def rows = ['C002,Brightside Co,,(01632) 960 456,SW1A 1AA,,2500.00',
            'C006,,orders@nobody.example,01632960111',          // short row
            'C008']                                              // id only

def defaultsUsed = 0
for (row in rows) {
    def f = row.split(',', -1)

    // Step 1: Read each column, or null if the row is too short
    // TODO: def name = f.size() > 1 ? f[1] : null   (also email [2], region [5], limit [6])


    // Step 2: Clean each value with ?. so that null never causes an exception
    // TODO: cleanName = name?.trim(); cleanEmail (trim, lower case); cleanRegion (trim, capitalize)


    // Step 3: Supply defaults with ?: and count how many were needed
    // TODO: '(no name)', 'no-email', 'Unknown'
    // TODO: if (!cleanName) defaultsUsed++   (and the same for email and region)


    // Step 4: Convert the limit only if it is present and numeric; default 0
    // TODO: limit?.trim()?.isBigDecimal() ? ... : 0


    // Step 5: Print the cleaned record
    // TODO

}
// TODO: print the number of defaults applied

