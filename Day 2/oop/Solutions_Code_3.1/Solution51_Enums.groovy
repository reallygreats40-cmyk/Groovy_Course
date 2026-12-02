// Solution51_Enums.groovy
// Activity 51: Use enums with fields and methods to classify stock.

// Step 1: An enum with a threshold field, ordered from the highest threshold down
enum StockLevel {
    OVER(300), OK(20), LOW(1), OUT(0)
    final int minimum
    StockLevel(int minimum) { this.minimum = minimum }

    // Step 2: A static method that picks the level for a quantity
    static StockLevel of(int quantity) {
        values().find { quantity >= it.minimum } ?: OUT     // negative stock counts as OUT
    }
    boolean needsAction() { this in [LOW, OUT] }
}

// Step 3: An enum for units, with a description and a behaviour flag
enum UnitOfMeasure {
    EA('each', false), KG('kilogram', true), PK('pack', false)
    final String description
    final boolean weighed
    UnitOfMeasure(String description, boolean weighed) { this.description = description; this.weighed = weighed }
}

def counts = [:]
for (line in new File('data/inventory.csv').readLines().drop(1)) {
    def f = line.split(',', -1)
    def level = StockLevel.of(f[3].toInteger())
    def unit = UnitOfMeasure.valueOf(f[4])                     // text -> enum constant

    // Step 4: Switch on the enum to choose an action
    def action = switch (level) {
        case StockLevel.OUT  -> 'reorder now'
        case StockLevel.LOW  -> 'reorder soon'
        case StockLevel.OVER -> 'check overstock'
        default              -> ''
    }
    counts[level] = (counts[level] ?: 0) + 1
    println "${f[0]} ${f[3].padLeft(4)} ${unit.description.padRight(8)} " +
            "${unit.weighed ? 'weighed' : '       '} ${level.toString().padRight(4)} ${action}"
}

// Step 5: Enum values sort in declaration order
println "counts: ${counts.sort()}"
println "needing action: ${StockLevel.values().findAll { it.needsAction() }}"
