// Activity55_Traits.groovy
// Activity 55: Compose a stock adjustment class from reusable traits.

// Step 1: trait ChangeTracking: List<String> changes = []; void record(String what)
// TODO

// Step 2: trait Checkable: abstract List<String> issues(); boolean isAcceptable()
// TODO

// Step 3: trait Priced: BigDecimal valueOfChange() -> (getUnitsChanged() x getUnitCost()).abs()
// TODO

// Step 4: class StockAdjustment implements the three traits, with properties
//         sku, unitsChanged (int), unitCost, reason; issues(): reason required, no change,
//         change over 100 units needs reason 'stocktake'; void approve(String by)
// TODO


// Step 5: Create the four adjustments below (as StockAdjustment objects), record
//         "created", approve acceptable ones, and print each with its value, status,
//         issues and change log
//   SKU-005  -6   1.45 'damaged'     SKU-007 -150 0.95 'spillage'
//   SKU-004  24   6.50 ''            SKU-002  120 1.85 'stocktake'
// TODO

