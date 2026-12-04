// S100_SyntaxErrors.groovy
// Syntax (compile-time) errors stop a file from running at all. Here each broken
// snippet is compiled with GroovyShell so that we can read the compiler's message.
// Note: the line reported is where the compiler NOTICED the problem, often after the mistake.
import org.codehaus.groovy.control.MultipleCompilationErrorsException

def broken = [
    'missing closing brace'   : 'def total(list) {\n    list.sum()\n',
    'unclosed string'         : "println 'Leeds\nprintln 'York'",
    'missing bracket'         : 'def xs = [1, 2, 3\nprintln xs',
    'keyword as a name'       : 'def class = 3',
    'unknown class (import)'  : 'def d = new LocalDate()',
    'misspelt keyword'        : 'retrun 5\ndef f() { }',
]

broken.each { label, code ->
    try {
        new GroovyShell().parse(code, 'Snippet.groovy')
        println "${label.padRight(24)} COMPILES: Groovy reads it as a call to a method retrun(5),"
        println "${''.padRight(24)} so the mistake appears only when the code runs"
    } catch (MultipleCompilationErrorsException e) {
        def first = e.errorCollector.errors[0]
        def cause = first.cause
        def msg = cause.message.readLines()[0].replaceAll(/ @ line \d+, column \d+\.$/, '')
        println "${label.padRight(24)} line ${cause.line}, col ${cause.startColumn}: ${msg}"
    }
}
