// Solution40_ClaimsPipeline.groovy
// Activity 40: Expense claims pipeline: check the rules, validate, de-duplicate,
// cap at configured limits, route for approval, and write the results.
// Arguments (optional): [claimsFile] [limitsFile] [outputFolder]
import java.time.DayOfWeek
import java.time.LocalDate

// Step 1: Configuration and loading, with clear exit codes
def claimsFile = new File(args.length > 0 ? args[0] : 'data/claims.csv')
def limitsFile = new File(args.length > 1 ? args[1] : 'data/category_limits.csv')
def outDir     = new File(args.length > 2 ? args[2] : 'output')
for (f in [claimsFile, limitsFile]) {
    if (!f.exists()) {
        System.err.println "ERROR: ${f} not found"
        System.exit(1)
    }
}
def limits = [:]
for (line in limitsFile.readLines().drop(1)) {
    def f = line.split(',')
    limits[f[0]] = [limit: f[1].toBigDecimal(), receiptOver: f[2].toBigDecimal()]
}
def lines  = claimsFile.readLines()
def header = lines[0].split(',') as List
def claims = lines.drop(1).collect { line ->
    [header, line.split(',', -1)*.trim()].transpose().collectEntries()
}

// Step 2: The routing rule, checked against known examples before any data is processed
def approverFor = { c, BigDecimal amt ->
    switch (true) {
        case c.category == 'Equipment':                  return 'IT Manager'
        case amt > 1000:                                 return 'Finance Director'
        case c.category == 'Gifts':                      return 'Compliance'
        case amt > 250:                                  return 'Department Head'
        case c.grade in ['G4', 'G5'] && amt <= 100:      return 'Budget Holder'
        default:                                         return 'Line Manager'
    }
}
def checks = [[[category: 'Equipment', grade: 'G1'], 50.00,   'IT Manager'],
              [[category: 'Travel',    grade: 'G1'], 1000.01, 'Finance Director'],
              [[category: 'Travel',    grade: 'G1'], 250.00,  'Line Manager'],
              [[category: 'Meals',     grade: 'G5'], 100.00,  'Budget Holder']]
def failedChecks = checks.findAll { c, amt, expected -> approverFor(c, amt) != expected }
if (failedChecks) {
    System.err.println "ERROR: routing rule failed ${failedChecks.size()} check(s)"
    System.exit(2)
}

// Step 3: Validate each claim; de-duplicate; decide the status and payable amount
def seen = [] as Set
def results = []
for (c in claims) {
    def problems = []
    def amt  = c.amount.isBigDecimal() ? c.amount.toBigDecimal() : null
    def rule = limits[c.category]
    def key  = "${c.employee}|${c.claim_date}|${c.category}|${c.amount}"
    def day  = LocalDate.parse(c.claim_date).dayOfWeek
    if (amt == null)          problems << 'ERROR amount missing'
    if (!rule)                problems << 'ERROR unknown category'
    if (!seen.add(key))       problems << 'ERROR duplicate'
    if (amt != null && rule) {
        if (amt > rule.receiptOver && c.receipt != 'Y') problems << 'ERROR receipt missing'
        if (amt > rule.limit)                           problems << 'WARN capped at limit'
    }
    if (day in [DayOfWeek.SATURDAY, DayOfWeek.SUNDAY]) problems << 'WARN weekend'

    def status = problems.any { it.startsWith('ERROR') } ? 'REJECT' :
                 problems                                ? 'REVIEW' : 'APPROVE'
    def payable = status == 'REJECT' ? 0.00 : [amt, rule.limit].min()
    def approver = status == 'REJECT' ? '' : approverFor(c, amt)
    results << c + [status: status, payable: payable, approver: approver, problems: problems.join('; ')]
}

// Step 4: Write one CSV per status
outDir.mkdirs()
for (status in ['APPROVE', 'REVIEW', 'REJECT']) {
    def rows = results.findAll { it.status == status }
    def out = new File(outDir, "claims_${status.toLowerCase()}.csv")
    def csvLines = rows.collect { r ->
        [r.claim_id, r.employee, r.category, r.amount, r.payable, r.approver, r.problems].join(',')
    }
    out.text = 'claim_id,employee,category,amount,payable,approver,problems\n' +
               csvLines.join('\n') + '\n'
}

// Step 5: Summary by status and by approver; rejects on stderr
results.countBy { it.status }.each { s, n -> println "${s.padRight(7)} ${n}" }
results.findAll { it.approver }.groupBy { it.approver }.sort().each { a, rows ->
    println "  ${a.padRight(17)} ${rows.size()} claim(s), payable ${rows.sum { it.payable }}"
}
results.findAll { it.status == 'REJECT' }.each {
    System.err.println "REJECT ${it.claim_id}: ${it.problems}"
}
println "Total payable ${results.sum { it.payable }} of ${results.size()} claims -> ${outDir}/"
