// Activity51_Enums.groovy
// Activity 51: Use enums with fields and methods to classify stock.

// Step 1: enum StockLevel with constants OVER(300), OK(20), LOW(1), OUT(0),
//         a final int minimum field and a constructor
enum StockLevel {
    OUT        // TODO: replace with the four constants and their minimums

    // Step 2: static StockLevel of(int quantity): the first value whose minimum
    //         is <= quantity, or OUT; and boolean needsAction() -> LOW or OUT
    // TODO
}

// Step 3: enum UnitOfMeasure: EA('each', false), KG('kilogram', true), PK('pack', false)
//         with fields description and weighed
enum UnitOfMeasure {
    EA         // TODO: complete
}

def counts = [:]
// Step 4: For each inventory line: level = StockLevel.of(quantity),
//         unit = UnitOfMeasure.valueOf(f[4]); choose an action with a switch expression
//         (OUT 'reorder now', LOW 'reorder soon', OVER 'check overstock'); count levels
// TODO


// Step 5: Print counts.sort() and the levels where needsAction() is true
// TODO

