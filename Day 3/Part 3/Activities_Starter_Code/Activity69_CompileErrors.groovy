// Activity69_CompileErrors.groovy
// Activity 69: Each snippet below contains ONE syntax error. The script compiles each
// snippet and prints the compiler's message, or the snippet's output when it compiles.
// Step 1: Run the script and read each message: which line, which column, what was expected?
// Step 2: Fix the snippets one at a time (edit the text inside the quotes) and run again.
// Step 3: Next to each snippet, write a comment naming the error and the fix.
// Step 4: Continue until all seven snippets compile and print their output.
import org.codehaus.groovy.control.MultipleCompilationErrorsException

def snippets = [
    'amount list'   : '''def amounts = [45.20, 12.99, 64.80
println amounts.sum()''',
    'debits only'   : '''def ts = [[type: 'debit', amount: 5], [type: 'credit', amount: 9]]
println ts.findAll { it.type == 'debit' *.amount''',
    'greeting'      : '''def name = "Ada
println "Hello ${name}"''',
    'fee method'    : '''def fee(amount) {
    amount * 0.005

println fee(100)''',
    'date'          : '''LocalDate d = LocalDate.parse('2026-11-10')
println d.dayOfWeek''',
    'category name' : '''def class = 'Food'
println class''',
    'map literal'   : '''def t = [id: 'T1' amount: 5]
println t'''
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
