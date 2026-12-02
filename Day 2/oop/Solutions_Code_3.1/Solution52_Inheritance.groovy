// Solution52_Inheritance.groovy
// Activity 52: A class hierarchy for inventory lines: base class plus two subclasses.
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// Step 1: The base class with shared properties and behaviour
class InventoryLine {
    String sku, name
    int quantity
    BigDecimal unitCost
    BigDecimal value() { quantity * unitCost }
    String label() { "${sku} ${name}" }
}

// Step 2: A perishable line adds an expiry date and changes the valuation
class PerishableLine extends InventoryLine {
    LocalDate expiry
    long daysLeft(LocalDate today) { ChronoUnit.DAYS.between(today, expiry) }
    BigDecimal valueOn(LocalDate today) {
        def d = daysLeft(today)
        d < 0 ? 0.00 : d <= 3 ? (value() * 0.5).setScale(2, java.math.RoundingMode.HALF_UP) : value()
    }
    @Override String label() { super.label() + " (expires ${expiry})" }
}

// Step 3: A hazardous line adds a hazard class and a storage note
class HazardousLine extends InventoryLine {
    String hazardClass
    String storageNote() { hazardClass in ['3', '8'] ? 'store in ventilated cabinet' : 'store away from heat' }
    @Override String label() { super.label() + " [hazard class ${hazardClass}]" }
}

// Step 4: A factory method chooses the right subclass for each row
InventoryLine createLine(String[] f) {
    def common = [sku: f[0], name: f[1], quantity: f[3].toInteger(), unitCost: f[5].toBigDecimal()]
    if (f[7]) return new PerishableLine(common + [expiry: LocalDate.parse(f[7])])
    if (f[8]) return new HazardousLine(common + [hazardClass: f[8]])
    new InventoryLine(common)
}

// Step 5: Process the lines, using subclass features where they exist
def today = LocalDate.parse('2026-11-10')
def lines = new File('data/inventory.csv').readLines().drop(1).collect { createLine(it.split(',', -1)) }
for (line in lines) {
    def note = line instanceof PerishableLine ? "days left ${line.daysLeft(today)}, value ${line.valueOn(today)}" :
               line instanceof HazardousLine  ? line.storageNote() : "value ${line.value()}"
    println "${line.getClass().simpleName.padRight(14)} ${line.label().padRight(44)} ${note}"
}
println "counts by type: ${lines.countBy { it.getClass().simpleName }}"
