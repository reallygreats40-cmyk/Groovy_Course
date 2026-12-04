// Solution69_CompileErrors.groovy
// Activity 69: Each snippet had one syntax error. The comment after each snippet names
// the error message and the fix.
import org.codehaus.groovy.control.MultipleCompilationErrorsException

def snippets = [
    'amount list'   : '''def amounts = [45.20, 12.99, 64.80]
println amounts.sum()''',                                   // was: missing ]  -> Unexpected input: 'println'
    'debits only'   : '''def ts = [[type: 'debit', amount: 5], [type: 'credit', amount: 9]]
println ts.findAll { it.type == 'debit' }*.amount''',      // was: missing }  -> Unexpected input
    'greeting'      : '''def name = "Ada"
println "Hello ${name}"''',                                 // was: unclosed string -> Unexpected character
    'fee method'    : '''def fee(amount) {
    amount * 0.005
}
println fee(100)''',                                        // was: missing } -> Unexpected input at end
    'date'          : '''import java.time.LocalDate
LocalDate d = LocalDate.parse('2026-11-10')
println d.dayOfWeek''',                                     // was: no import -> unable to resolve class
    'category name' : '''def category = 'Food'
println category''',                                        // was: 'class' is a keyword
    'map literal'   : '''def t = [id: 'T1', amount: 5]
println t'''                                                // was: missing comma between entries
]

snippets.each { label, code ->
    try {
        def script = new GroovyShell().parse(code)
        print "${label.padRight(14)} compiles, output: "
        script.run()
    } catch (MultipleCompilationErrorsException e) {
        def c = e.errorCollector.errors[0].cause
        println "${label.padRight(14)} line ${c.line}: ${c.message.readLines()[0].replaceAll(/ @ line.*/, '')}"
    }
}
