// S104_DebuggingWorkflow.groovy
// A systematic approach: reproduce, isolate, inspect, fix, then protect with a check.
// The task: the mean temperature per station, from data/readings.csv.

def lines = new File('data/readings.csv').readLines().drop(1)

// --- Buggy version: it runs, but the answer is wrong -------------------------------
def buggy = lines.collect { it.split(',') }
                 .groupBy { it[0] }
                 .collectEntries { st, rs -> [st, rs.sum { it[2] ?: 0 } ] }
println "buggy  : ${buggy}"

// 1. Reproduce with a tiny input whose answer you know
def tiny = ['ST01,d1,8.5', 'ST01,d2,7.1']
def tinyResult = tiny.collect { it.split(',') }.groupBy { it[0] }
                     .collectEntries { st, rs -> [st, rs.sum { it[2] }] }
println "tiny   : ${tinyResult}"

// 2. Inspect intermediate values: what type is it[2]?
def value = tiny[0].split(',')[2]
println "inspect: ${value.inspect()} is a ${value.getClass().simpleName}"
// -> '8.5' is a String, so sum() joins text: '8.57.1'. Two more problems in the real data:
//    an empty temperature, and a duplicated row (ST01, 2026-11-02).

// 3. Fix: convert to numbers, skip blanks, remove duplicates, and divide by the count
def rows = lines.unique().collect { it.split(',', -1) }
                .findAll { it[2] }
                .collect { [station: it[0], temp: it[2].toBigDecimal()] }
def fixed = rows.groupBy { it.station }
                .collectEntries { st, rs ->
                    [st, (rs.sum { it.temp } / rs.size()).setScale(2, java.math.RoundingMode.HALF_UP)]
                }
println "fixed  : ${fixed}"

// 4. Protect: checks that would have caught the bug
assert fixed.values().every { it instanceof BigDecimal }
assert fixed.ST01 == 7.80          // (8.5 + 7.1) / 2, worked out by hand
println "checks passed"
