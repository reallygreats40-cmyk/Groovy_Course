// Activity08_MiniPipeline.groovy
// Activity 8: A small extract-validate-transform-load pipeline.
// Arguments (optional): [inputFile] [outputFolder]
import groovy.transform.TypeChecked

// Step 1: A type-checked helper that returns a reason, or '' if the row is valid
@TypeChecked
String rejectReason(String[] f, int expectedColumns) {
    // TODO: wrong number of columns -> return "expected ... columns, found ..."
    // TODO: quantity f[4] (trimmed) not an integer -> return a reason
    // TODO: unit_price f[5] (trimmed) not a decimal -> return a reason
    // TODO: order_date f[1]: split on '-', must have 3 parts and month in 1..12
    return ''
}

// Step 2: Configuration from arguments, with defaults
// TODO: inputFile from args[0] or 'data/orders.csv'; outDir from args[1] or 'output'


// Step 3: Extract - stop with exit code 1 if the input is missing
// TODO: check inputFile.exists(); read lines; header = lines[0].split(',')
// TODO: outDir.mkdirs(); create clean_orders.csv and rejected_orders.csv in outDir
// TODO: write headers: original header + ',line_total' and 'line,reason'


// Step 4: Validate and transform each record
def ok = 0, bad = 0
BigDecimal revenue = 0
// TODO: for each data line: f = line.split(',', -1); reason = rejectReason(f, header.length)
// TODO: if reason is non-empty -> append to rejected file, print REJECT to System.err, bad++
// TODO: else -> trim the customer, lineTotal = quantity * unit_price,
//       append the cleaned row plus lineTotal to the clean file, add to revenue, ok++


// Step 5: Load summary for the operator
// TODO: print "Read N | clean ok | rejected bad | revenue R" and the output paths

