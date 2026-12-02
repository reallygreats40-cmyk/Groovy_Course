// RunAllTests.groovy
// Runs the eight step tests in order and stops at the first failure.
def tests = (1..8).collect { n -> new File('tests').listFiles().find { it.name.startsWith(String.format('Test%02d_', n)) } }
def shell = new GroovyShell(this.class.classLoader)
tests.each { shell.run(it, [] as String[]) }
println 'All steps passed.'
