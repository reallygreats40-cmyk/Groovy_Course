// Solution53_AbstractPolicies.groovy
// Activity 53: An abstract reorder policy with three concrete policies, used polymorphically.

// Step 1: The abstract class: a template method plus one abstract method
abstract class ReorderPolicy {
    String recommend(Map item) {
        int qty = Math.max(0, orderQuantity(item))
        qty == 0 ? "${item.sku}: no order (${policyName()})" :
                   "${item.sku}: order ${qty} ${item.unit} (${policyName()})"
    }
    abstract int orderQuantity(Map item)
    String policyName() { getClass().simpleName }
}

// Step 2: Three concrete policies, each implementing orderQuantity differently
class FixedQuantityPolicy extends ReorderPolicy {
    int reorderPoint, batch
    int orderQuantity(Map item) { item.quantity <= reorderPoint ? batch : 0 }
}
class TopUpPolicy extends ReorderPolicy {
    int minimum, maximum
    int orderQuantity(Map item) { item.quantity < minimum ? maximum - item.quantity : 0 }
}
class LeadTimePolicy extends ReorderPolicy {
    int dailyDemand, safetyDays
    int orderQuantity(Map item) {
        int needed = dailyDemand * (item.leadDays + safetyDays)
        needed - item.quantity
    }
}

// Step 3: Load items, adding each supplier's lead time
def lead = new File('data/suppliers.csv').readLines().drop(1).collectEntries { line ->
    def f = line.split(',', -1)
    [(f[0]): f[4].toInteger()]                         // supplier id -> lead days
}
def items = new File('data/inventory.csv').readLines().drop(1).collect { line ->
    def f = line.split(',', -1)
    [sku: f[0], category: f[2], quantity: f[3].toInteger(), unit: f[4], leadDays: lead[f[6]]]
}

// Step 4: Choose a policy object per category; the variable type is the abstract class
Map<String, ReorderPolicy> policies = [
    Food    : new LeadTimePolicy(dailyDemand: 6, safetyDays: 2),
    Cleaning: new TopUpPolicy(minimum: 10, maximum: 60),
    Hardware: new FixedQuantityPolicy(reorderPoint: 15, batch: 24)]

// Step 5: The loop calls recommend() without knowing which policy it holds
for (item in items) println policies[item.category].recommend(item)
