// Solution09_StringTypes.groovy
// Activity 9: Choose the right string literal and use interpolation.

def id = 'C002'
def name = 'Brightside Co'
def region = 'South'
def creditLimit = 2500.00

// Step 1: A plain single-quoted string and an interpolated double-quoted one
def label = 'Customer'
def summary = "${label} ${id}: ${name}"
println summary
println "${label.class.simpleName} / ${summary.class.simpleName}"

// Step 2: Interpolate an expression (credit limit with 10% added)
println "Proposed limit for ${id}: ${(creditLimit * 1.10).setScale(2, java.math.RoundingMode.HALF_UP)}"

// Step 3: Show that single quotes do not interpolate
println 'Template: ${name} in ${region}'

// Step 4: A triple-quoted address label, with indentation removed
def addressLabel = """\
    ${name.toUpperCase()}
    Region: ${region}
    Account: ${id}""".stripIndent()
println addressLabel

// Step 5: Check the id format (C + 3 digits) with string methods
println "Valid id? ${id.startsWith('C') && id.size() == 4 && id.drop(1).isInteger()}"
