// Solution56_ObjectPipeline.groovy
// Activity 56: An object-oriented inventory pipeline that brings together classes,
// enums, inheritance, an abstract class, an interface and a trait.
// Arguments (optional): [inventoryFile] [outputFolder]
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// Step 1: The data model: an enum, a base class and a subclass
enum ItemStatus { OK, LOW_STOCK, EXPIRING, EXPIRED, INVALID }

class PipelineItem {
    String sku, name, category
    int quantity
    BigDecimal unitCost
    ItemStatus status = ItemStatus.OK
    List<String> notes = []
    BigDecimal value() { status == ItemStatus.INVALID ? 0.00 : quantity * unitCost }
}
class PerishablePipelineItem extends PipelineItem {
    LocalDate expiry
    @Override BigDecimal value() {
        status == ItemStatus.EXPIRED ? 0.00 : super.value()
    }
}

// Step 2: The step contract (interface), shared behaviour (abstract class) and a trait
interface InventoryStep { void run(List<PipelineItem> items) }

trait StepLogging {
    List<String> log = []
    void note(String msg) { log << "${getClass().simpleName}: ${msg}".toString() }
}

abstract class ItemCheckStep implements InventoryStep, StepLogging {
    void run(List<PipelineItem> items) {
        int changed = 0
        for (item in items) if (item.status != ItemStatus.INVALID && check(item)) changed++
        note("${changed} item(s) flagged")
    }
    abstract protected boolean check(PipelineItem item)   // true = item was flagged
}

// Step 3: Concrete steps
class ValidateItems extends ItemCheckStep {
    protected boolean check(PipelineItem i) {
        if (i.quantity >= 0) return false
        i.status = ItemStatus.INVALID
        i.notes << 'negative quantity'
        true
    }
}
class FlagLowStock extends ItemCheckStep {
    int threshold
    protected boolean check(PipelineItem i) {
        if (i.quantity >= threshold) return false
        i.status = ItemStatus.LOW_STOCK
        i.notes << "below ${threshold}"
        true
    }
}
class FlagExpiry extends ItemCheckStep {
    LocalDate today
    int warnDays
    protected boolean check(PipelineItem i) {
        if (!(i instanceof PerishablePipelineItem)) return false
        long days = ChronoUnit.DAYS.between(today, i.expiry)
        if (days > warnDays) return false
        i.status = days < 0 ? ItemStatus.EXPIRED : ItemStatus.EXPIRING
        i.notes << (days < 0 ? 'expired' : "expires in ${days} day(s)")
        true
    }
}

// Step 4: The pipeline class runs any list of steps in order
class InventoryPipeline {
    List<InventoryStep> steps
    void process(List<PipelineItem> items) { steps.each { it.run(items) } }
}

def input  = new File(args.length > 0 ? args[0] : 'data/inventory.csv')
def outDir = new File(args.length > 1 ? args[1] : 'output')
def items = input.readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    def props = [sku: f[0], name: f[1], category: f[2],
                 quantity: f[3].toInteger(), unitCost: f[5].toBigDecimal()]
    f[7] ? new PerishablePipelineItem(props + [expiry: LocalDate.parse(f[7])]) : new PipelineItem(props)
}
def pipeline = new InventoryPipeline(steps: [
    new ValidateItems(),
    new FlagLowStock(threshold: 20),
    new FlagExpiry(today: LocalDate.parse('2026-11-10'), warnDays: 3)])  // later steps win
pipeline.process(items)

// Step 5: Outputs: a CSV of all items, and a summary by status
outDir.mkdirs()
def csv = new File(outDir, 'inventory_status.csv')
def csvLines = items.collect { [it.sku, it.name, it.status, it.value(), it.notes.join('; ')].join(',') }
csv.text = 'sku,name,status,value,notes\n' + csvLines.join('\n') + '\n'
pipeline.steps.each { println it.log.join('\n') }
items.groupBy { it.status }.sort().each { status, list ->
    println "${status.toString().padRight(9)} ${list.size()}  ${list*.sku}"
}
println "stock value ${items.sum { it.value() }} -> ${csv.path}"
