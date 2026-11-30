// Solution08_MiniPipeline.groovy
// Activity 8: A small extract-validate-transform-load pipeline.
// Arguments (optional): [inputFile] [outputFolder]
import groovy.transform.TypeChecked

// Step 1: A type-checked helper that returns a reason, or '' if the row is valid
@TypeChecked
String rejectReason(String[] f, int expectedColumns) {
    if (f.length != expectedColumns)   return "expected ${expectedColumns} columns, found ${f.length}"
    if (!f[4].trim().isInteger())      return "quantity '${f[4]}' is not a whole number"
    if (!f[5].trim().isBigDecimal())   return "unit_price '${f[5]}' is not a number"
    String[] d = f[1].split('-')
    boolean dateOk = d.length == 3 && d[1].isInteger() && d[1].toInteger() in 1..12
    if (!dateOk)                       return "order_date '${f[1]}' is not valid"
    return ''
}

// Step 2: Configuration from arguments, with defaults
def inputFile = new File(args.length > 0 ? args[0] : 'data/orders.csv')
def outDir    = new File(args.length > 1 ? args[1] : 'output')

// Step 3: Extract - stop with exit code 1 if the input is missing
if (!inputFile.exists()) { System.err.println "ERROR: ${inputFile} not found"; System.exit(1) }
def lines  = inputFile.readLines()
def header = lines[0].split(',')
outDir.mkdirs()
def clean    = new File(outDir, 'clean_orders.csv')
def rejected = new File(outDir, 'rejected_orders.csv')
clean.text    = "${lines[0]},line_total\n"
rejected.text = "line,reason\n"

// Step 4: Validate and transform each record
def ok = 0, bad = 0
BigDecimal revenue = 0
for (line in lines.drop(1)) {
    def f = line.split(',', -1)
    def reason = rejectReason(f, header.length)
    if (reason) {                                   // non-empty String is true
        rejected << "\"${line}\",${reason}\n"
        System.err.println "REJECT ${f[0]}: ${reason}"
        bad++
    } else {
        def customer  = f[3].trim()
        def lineTotal = f[4].trim().toInteger() * f[5].trim().toBigDecimal()
        clean << "${f[0]},${f[1]},${f[2]},${customer},${f[4]},${f[5]},${lineTotal}\n"
        revenue += lineTotal
        ok++
    }
}

// Step 5: Load summary for the operator
println "Read ${lines.size() - 1} | clean ${ok} | rejected ${bad} | revenue ${revenue}"
println "Outputs: ${clean.path}, ${rejected.path}"
