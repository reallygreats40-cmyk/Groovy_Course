// Activity09_StringTypes.groovy
// Activity 9: Choose the right string literal and use interpolation.

def id = 'C002'
def name = 'Brightside Co'
def region = 'South'
def creditLimit = 2500.00

// Step 1: A plain single-quoted string and an interpolated double-quoted one
// TODO: def label = 'Customer'
// TODO: def summary = "<label> <id>: <name>" using ${...}
// TODO: print summary, then the class simpleName of label and of summary


// Step 2: Interpolate an expression (credit limit with 10% added)
// TODO: "Proposed limit for ${id}: ${ <expression> }"
//       round with .setScale(2, java.math.RoundingMode.HALF_UP)


// Step 3: Show that single quotes do not interpolate
// TODO: println 'Template: ${name} in ${region}'


// Step 4: A triple-quoted address label, with indentation removed
// TODO: three lines: name in upper case, "Region: ...", "Account: ..."
//       start with """\ and finish with .stripIndent()


// Step 5: Check the id format (C + 3 digits) with string methods
// TODO: print "Valid id? ..." using startsWith('C'), size() == 4 and drop(1).isInteger()

