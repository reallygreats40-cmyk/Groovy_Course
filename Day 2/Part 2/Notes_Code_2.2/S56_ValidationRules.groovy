// S56_ValidationRules.groovy
// Validation rules with severities: ERRORs reject a record, WARNings flag it.

// Each rule: a severity, a message, and a test that is TRUE when the record is fine
def rules = [
    [level: 'ERROR', message: 'amount missing',          test: { r -> r.amount != null }],
    [level: 'ERROR', message: 'amount must be positive', test: { r -> r.amount == null || r.amount > 0 }],
    [level: 'WARN',  message: 'amount unusually high',   test: { r -> r.amount == null || r.amount <= 1000 }],
    [level: 'WARN',  message: 'no customer reference',   test: { r -> r.ref }]
]

def evaluate = { record ->
    def failed = rules.findAll { !it.test(record) }
    def status = failed.any { it.level == 'ERROR' } ? 'REJECT' :
                 failed ? 'REVIEW' : 'ACCEPT'
    [status: status, problems: failed.collect { "${it.level}: ${it.message}" }]
}

def records = [[id: 'P1', amount: 250.00, ref: 'AC-17'],
               [id: 'P2', amount: 1800.00, ref: ''],
               [id: 'P3', amount: -40.00, ref: 'AC-02'],
               [id: 'P4', amount: null, ref: 'AC-09']]
for (r in records) {
    def result = evaluate(r)
    println "${r.id} ${result.status.padRight(6)} ${result.problems}"
}
