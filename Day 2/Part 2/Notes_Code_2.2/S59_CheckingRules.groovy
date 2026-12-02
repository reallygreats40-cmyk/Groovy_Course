// S59_CheckingRules.groovy
// Check business rules against a table of examples with known answers.
// (Day 3 introduces unit testing; this is the same idea in a plain script.)

def band = { BigDecimal amount ->
    if (amount < 100)       'small'
    else if (amount < 1000) 'medium'
    else                    'large'
}

// Boundary values are where rules usually go wrong: test both sides
def examples = [[99.99, 'small'], [100.00, 'medium'], [999.99, 'medium'],
                [1000.00, 'large'], [0.00, 'small']]

def failures = 0
for (e in examples) {
    def (input, expected) = e
    def actual = band(input)
    def ok = actual == expected
    if (!ok) failures++
    println "${ok ? 'PASS' : 'FAIL'}  band(${input}) = ${actual}" + (ok ? '' : "  expected ${expected}")
}
println failures ? "${failures} rule check(s) failed" : 'All rule checks passed'
if (failures) System.exit(2)          // stop a pipeline that would use a broken rule
