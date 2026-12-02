// S80_ObjectPipeline.groovy
// Object-oriented design for a pipeline: an interface for steps, an abstract
// base class for shared behaviour, small step classes, and a runner.

interface RecordStep {
    List<Map> apply(List<Map> rows)
}

abstract class CountingStep implements RecordStep {     // shared behaviour for all steps
    String name
    int inCount, outCount
    List<Map> apply(List<Map> rows) {
        inCount = rows.size()
        def result = process(rows)
        outCount = result.size()
        result
    }
    abstract protected List<Map> process(List<Map> rows)
    String toString() { "${name.padRight(16)} ${inCount} -> ${outCount}" }
}

class DropIncomplete extends CountingStep {
    List<String> required
    protected List<Map> process(List<Map> rows) { rows.findAll { r -> required.every { r[it] } } }
}
class AddRevenue extends CountingStep {
    protected List<Map> process(List<Map> rows) {
        rows.collect { it + [revenue: it.quantity.toInteger() * it.unit_price.toBigDecimal()] }
    }
}
class KeepRegions extends CountingStep {
    Set<String> regions
    protected List<Map> process(List<Map> rows) { rows.findAll { it.region in regions } }
}

class StepRunner {
    List<RecordStep> steps = []
    List<Map> run(List<Map> rows) {
        steps.inject(rows) { current, step -> step.apply(current) }   // output feeds next step
    }
}

def lines = new File('data/sales.csv').readLines()
def header = lines[0].split(',') as List
def rows = lines.drop(1).collect { line -> [header, line.split(',', -1) as List].transpose().collectEntries() }

def runner = new StepRunner(steps: [
    new DropIncomplete(name: 'drop incomplete', required: ['quantity', 'unit_price']),
    new KeepRegions(name: 'keep N/E', regions: ['North', 'East'] as Set),
    new AddRevenue(name: 'add revenue')])
def result = runner.run(rows)
runner.steps.each { println it }
println "revenue: ${result.sum { it.revenue }} from ${result*.order_id}"
