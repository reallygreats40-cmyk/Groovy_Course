// S68_MethodsAndClosures.groovy
// Methods and closures work together: hooks, method pointers and memoization.

// A method with a closure parameter: the caller plugs in what happens to each row
int processFile(String path, Closure onRow) {
    def count = 0
    new File(path).eachLine { line, n ->
        if (n > 1) { onRow(line.split(',', -1)); count++ }
    }
    count
}
def regions = [] as Set
def n = processFile('data/sales.csv') { f -> regions << f[2] }
println "${n} rows, regions ${regions}"

// A method pointer passes an existing method where a closure is expected
boolean hasQuantity(List f) { f[4] as boolean }
def rows = new File('data/sales.csv').readLines().drop(1)*.split(',', -1)*.toList()
println "rows with a quantity: ${rows.count(this.&hasQuantity)}"

// memoize(): remember results of an expensive lookup for repeated inputs
def calls = 0
def rateFor = { String currency ->
    calls++                                   // imagine a slow web service or database
    [GBP: 1.00, EUR: 0.86, USD: 0.79][currency]
}.memoize()
for (c in ['EUR', 'USD', 'EUR', 'EUR', 'USD']) rateFor(c)
println "5 lookups, ${calls} actual calls"
