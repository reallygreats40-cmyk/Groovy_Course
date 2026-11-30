// S24_SafeNavigation.groovy
// ?. calls a method or reads a property only if the value is not null.
// If the value is null, the whole expression is simply null.

String email = null                       // e.g. a missing field
// email.toLowerCase()                     // would throw NullPointerException
println email?.toLowerCase()              // null, no exception

email = '  Sales@Delta.example '
println email?.trim()?.toLowerCase()      // chain: sales@delta.example

// Records with missing values (maps are covered in topic 1.7)
def customer = [id: 'C002', name: 'Brightside Co', email: null, region: null]
println "email domain: ${customer.email?.split('@')?[1]}"     // ?[ ] safe index
println "region code : ${customer.region?.take(1)}"               // null

// Java objects that may return null work the same way
def setting = System.getenv('SALES_DATA_DIR')     // null if not set
println "data dir    : ${setting?.trim()}"
println "parent name : ${new File('sales.csv').parentFile?.name}" // no parent folder
