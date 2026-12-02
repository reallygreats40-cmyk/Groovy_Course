// S70_ReusablePipeline.groovy
// A script organised as small methods, each doing one job.
// The main flow at the bottom reads like a description of the pipeline.

List<Map> load(String path) {
    def lines = new File(path).readLines()
    def header = lines[0].split(',') as List
    lines.drop(1).collect { [header, it.split(',', -1) as List].transpose().collectEntries() }
}

Map split(List<Map> rows, Closure isValid) {
    [valid: rows.findAll(isValid), invalid: rows.findAll { !isValid(it) }]
}

List<Map> addRevenue(List<Map> rows) {
    rows.collect { it + [revenue: it.quantity.toInteger() * it.unit_price.toBigDecimal()] }
}

Map totalsBy(List<Map> rows, String field) {
    rows.groupBy { it[field] }.collectEntries { k, v -> [k, v.sum { it.revenue }] }.sort()
}

void report(Map totals, int rejected) {
    totals.each { k, v -> println "${k.padRight(8)} ${v}" }
    println "rejected rows: ${rejected}"
}

// ---- main flow ----
def rows   = load('data/sales.csv')
def parts  = split(rows) { it.quantity?.isInteger() }
def priced = addRevenue(parts.valid)
report(totalsBy(priced, 'product'), parts.invalid.size())
