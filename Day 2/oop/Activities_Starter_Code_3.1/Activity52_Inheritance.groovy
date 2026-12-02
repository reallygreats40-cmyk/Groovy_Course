// Activity52_Inheritance.groovy
// Activity 52: A class hierarchy for inventory lines: base class plus two subclasses.
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// Step 1: Base class InventoryLine: sku, name, quantity, unitCost;
//         BigDecimal value() and String label() -> "<sku> <name>"
class InventoryLine {
    // TODO
}

// Step 2: PerishableLine extends InventoryLine: LocalDate expiry;
//         long daysLeft(LocalDate today); BigDecimal valueOn(LocalDate today)
//         (expired -> 0.00, 3 days or less -> half value); override label() using super.label()
class PerishableLine extends InventoryLine {
    // TODO
}

// Step 3: HazardousLine extends InventoryLine: String hazardClass; String storageNote()
//         (classes '3' and '8' -> 'store in ventilated cabinet', else 'store away from heat');
//         override label()
class HazardousLine extends InventoryLine {
    // TODO
}

// Step 4: InventoryLine createLine(String[] f): build the common properties map, then
//         return a PerishableLine if f[7] (expiry) is set, a HazardousLine if f[8] is set,
//         otherwise an InventoryLine
// TODO


// Step 5: Create all lines; for each print the class name, label() and a note that uses
//         subclass features (instanceof); then count lines by class name
def today = LocalDate.parse('2026-11-10')
// TODO

