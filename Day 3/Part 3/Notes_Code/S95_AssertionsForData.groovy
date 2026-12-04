// S95_AssertionsForData.groovy
// Assertions as data checks: state what must be true of the data before using it.

def lines = new File('data/readings.csv').readLines()
def header = lines[0].split(',') as List
def rows = lines.drop(1).collect { [header, it.split(',', -1) as List].transpose().collectEntries() }

// 1. A list of named checks: each is a description and a closure that returns true or false
def checks = [
    'header has 4 columns'          : { header == ['station', 'date', 'temp', 'humidity'] },
    'every row has a station'       : { rows.every { it.station } },
    'every temp is present'         : { rows.every { it.temp } },
    'humidity is between 0 and 100' : { rows.every { it.humidity.toInteger() in 0..100 } },
    'no duplicate station + date'   : { rows.countBy { [it.station, it.date] }.every { it.value == 1 } }
]

// 2. Run every check, reporting failures instead of stopping at the first one
def failed = checks.findAll { name, check -> !check() }
checks.each { name, check -> println "${check() ? 'PASS' : 'FAIL'}  ${name}" }

// 3. A power assert on a failing check shows exactly which rows are wrong
try {
    assert rows.findAll { it.humidity.toInteger() > 100 }.isEmpty()
} catch (AssertionError e) {
    println e.message.readLines().take(4).join('\n')
}
println "${failed.size()} of ${checks.size()} checks failed"
