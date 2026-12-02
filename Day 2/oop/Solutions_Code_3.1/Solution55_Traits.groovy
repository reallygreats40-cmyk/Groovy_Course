// Solution55_Traits.groovy
// Activity 55: Compose a stock adjustment class from reusable traits.

// Step 1: A trait with state and behaviour: a change log
trait ChangeTracking {
    List<String> changes = []
    void record(String what) { changes << what }
}

// Step 2: A trait with an abstract method: classes supply their own checks
trait Checkable {
    abstract List<String> issues()
    boolean isAcceptable() { issues().isEmpty() }
}

// Step 3: A trait that relies on properties the class provides
trait Priced {
    BigDecimal valueOfChange() { (getUnitsChanged() * getUnitCost()).abs() }
}

// Step 4: A class that implements all three traits
class StockAdjustment implements ChangeTracking, Checkable, Priced {
    String sku
    int unitsChanged
    BigDecimal unitCost
    String reason

    List<String> issues() {
        def p = []
        if (!reason) p << 'reason required'
        if (unitsChanged == 0) p << 'no change'
        if (Math.abs(unitsChanged) > 100 && reason != 'stocktake') p << 'large change needs a stocktake reason'
        p
    }
    void approve(String by) { record("approved by ${by}") }
}

// Step 5: Process several adjustments
def adjustments = [
    new StockAdjustment(sku: 'SKU-005', unitsChanged: -6,   unitCost: 1.45, reason: 'damaged'),
    new StockAdjustment(sku: 'SKU-007', unitsChanged: -150, unitCost: 0.95, reason: 'spillage'),
    new StockAdjustment(sku: 'SKU-004', unitsChanged: 24,   unitCost: 6.50, reason: ''),
    new StockAdjustment(sku: 'SKU-002', unitsChanged: 120,  unitCost: 1.85, reason: 'stocktake')]
for (a in adjustments) {
    a.record("created: ${a.unitsChanged} units")
    if (a.acceptable) a.approve('stock controller')
    println "${a.sku} ${a.unitsChanged.toString().padLeft(5)} value ${a.valueOfChange().toString().padLeft(7)} " +
            "${a.acceptable ? 'OK      ' : 'REJECTED'} ${a.issues()} log ${a.changes}"
}
def first = adjustments[0]
println "is ChangeTracking? ${first instanceof ChangeTracking}, Checkable? ${first instanceof Checkable}"
