// Activity53_AbstractPolicies.groovy
// Activity 53: An abstract reorder policy with three concrete policies, used polymorphically.

// Step 1: abstract class ReorderPolicy with
//         String recommend(Map item)  -> "<sku>: order <n> <unit> (<policy>)" or "no order"
//         abstract int orderQuantity(Map item)
//         String policyName() -> getClass().simpleName
abstract class ReorderPolicy {
    // TODO
}

// Step 2: Three subclasses:
//   FixedQuantityPolicy (reorderPoint, batch): batch when quantity <= reorderPoint
//   TopUpPolicy (minimum, maximum): maximum - quantity when quantity < minimum
//   LeadTimePolicy (dailyDemand, safetyDays): dailyDemand x (leadDays + safetyDays) - quantity
class FixedQuantityPolicy extends ReorderPolicy {
    int orderQuantity(Map item) { 0 }     // TODO
}
class TopUpPolicy extends ReorderPolicy {
    int orderQuantity(Map item) { 0 }     // TODO
}
class LeadTimePolicy extends ReorderPolicy {
    int orderQuantity(Map item) { 0 }     // TODO
}

// Step 3: Load supplier lead days (supplier id -> lead_days) and the items as maps:
//         [sku:, category:, quantity:, unit:, leadDays:]
// TODO


// Step 4: Map<String, ReorderPolicy> policies: Food -> LeadTimePolicy(6, 2),
//         Cleaning -> TopUpPolicy(10, 60), Hardware -> FixedQuantityPolicy(15, 24)
// TODO


// Step 5: For each item, print policies[item.category].recommend(item)
// TODO

println 'Starter file: complete the TODO steps, then run again.'
