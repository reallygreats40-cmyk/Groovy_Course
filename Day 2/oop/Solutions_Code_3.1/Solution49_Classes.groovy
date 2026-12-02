// Solution49_Classes.groovy
// Activity 49: Model suppliers as objects with properties, derived properties and methods.

// Step 1: A class with typed properties
class Supplier {
    String supplierId
    String name
    String country
    BigDecimal rating          // may be null: not yet rated
    int leadDays

    // Step 2: A derived (read-only) property and a method
    boolean isLocal() { country == 'UK' }
    String ratingBand() {
        if (rating == null) return 'unrated'
        rating >= 4.5 ? 'preferred' : rating >= 4.0 ? 'approved' : 'review'
    }
    String toString() { "${supplierId} ${name}" }
}

// Step 3: Create one object per CSV row with the map constructor
def suppliers = []
for (line in new File('data/suppliers.csv').readLines().drop(1)) {
    def f = line.split(',', -1)
    suppliers << new Supplier(supplierId: f[0], name: f[1], country: f[2],
                              rating: f[3] ? f[3].toBigDecimal() : null,
                              leadDays: f[4].toInteger())
}

// Step 4: Use properties and methods on each object
for (s in suppliers) {
    println "${s.toString().padRight(22)} ${s.country.padRight(9)} local=${s.local.toString().padRight(5)} " +
            "lead ${s.leadDays.toString().padLeft(2)}d  ${s.ratingBand()}"
}

// Step 5: Work with the list of objects
def rated = suppliers.findAll { it.rating != null }
println "best rated   : ${rated.max { it.rating }}"
println "local        : ${suppliers.findAll { it.local }*.name}"
def averageLead = suppliers.sum { it.leadDays } / suppliers.size()
println "average lead : ${averageLead.setScale(1, java.math.RoundingMode.HALF_UP)} days"
