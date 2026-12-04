// RunTests.groovy
// Runs JUnit 4 test classes and prints one line per test, then a summary.
// Eclipse's JUnit view shows the same information as a green or red bar.
import org.junit.runner.Description
import org.junit.runner.JUnitCore
import org.junit.runner.notification.Failure
import org.junit.runner.notification.RunListener

def testClasses = args ? args as List : ['Activity66_TransactionParserTest', 'Activity67_ParserErrorsTest',
                                         'Activity68_FeeCalculatorTest', 'Activity72_BudgetPipelineTest']
testClasses.each { name ->
    def failures = [:]
    def core = new JUnitCore()
    core.addListener(new RunListener() {
        void testFailure(Failure f) { failures[f.description.methodName] = f }
    })
    def started = []
    core.addListener(new RunListener() {
        void testStarted(Description d) { started << d.methodName }
    })
    def result = core.run(Class.forName(name))
    println "== ${name}"
    started.sort().each { m ->                       // alphabetical order
        def f = failures[m]
        if (!f) {
            println "  PASS  ${m}"
        } else {
            def kind = f.exception instanceof AssertionError ? 'FAIL ' : 'ERROR'
            def msg = (f.exception.message ?: '').readLines().findAll { it.trim() }
            println "  ${kind} ${m}: ${f.exception.getClass().simpleName}: ${msg ? msg[0] : ''}"
            if (msg.size() > 1 && msg[0].startsWith('assert')) {      // show the power assert diagram
                msg.drop(1).take(4).each { l ->
                    println '          ' + (l.size() > 100 ? l.take(100) + ' ...' : l)
                }
            }
        }
    }
    println "  ${result.runCount} run, ${result.failureCount} failed"
}
