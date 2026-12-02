// Activity56_ObjectPipeline.groovy
// Activity 56: An object-oriented inventory pipeline that brings together classes,
// enums, inheritance, an abstract class, an interface and a trait.
// Arguments (optional): [inventoryFile] [outputFolder]
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// Step 1: enum ItemStatus { OK, LOW_STOCK, EXPIRING, EXPIRED, INVALID }
//         class PipelineItem (sku, name, category, quantity, unitCost, status = OK,
//         notes = [], BigDecimal value() -> 0.00 if INVALID)
//         class PerishablePipelineItem extends PipelineItem (LocalDate expiry; value() -> 0.00 if EXPIRED)
// TODO


// Step 2: interface InventoryStep { void run(List<PipelineItem> items) }
//         trait StepLogging { List<String> log = []; void note(String msg) }
//         abstract class ItemCheckStep implements InventoryStep, StepLogging:
//           run() calls check(item) for every item that is not INVALID, counts true
//           results and notes "<n> item(s) flagged"; abstract protected boolean check(PipelineItem)
// TODO


// Step 3: Steps: ValidateItems (negative quantity -> INVALID), FlagLowStock (threshold),
//         FlagExpiry (today, warnDays: expired or expiring soon; perishables only)
// TODO


// Step 4: class InventoryPipeline { List<InventoryStep> steps; void process(items) }
//         Build items from the CSV (PerishablePipelineItem when expiry is set), then run
//         ValidateItems, FlagLowStock(20) and FlagExpiry(2026-11-10, 3 days)
// TODO


// Step 5: Write output/inventory_status.csv (sku,name,status,value,notes), print each
//         step's log, counts by status, and the total stock value
// TODO

