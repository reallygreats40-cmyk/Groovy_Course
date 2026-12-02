// Activity49_Classes.groovy
// Activity 49: Model suppliers as objects with properties, derived properties and methods.

// Step 1: A class with typed properties: supplierId, name, country (String),
//         rating (BigDecimal, may be null), leadDays (int)
class Supplier {
    // TODO: properties

    // Step 2: boolean isLocal() -> country == 'UK'  (read as s.local)
    //         String ratingBand(): null -> 'unrated', >= 4.5 'preferred', >= 4.0 'approved', else 'review'
    //         String toString() -> "<supplierId> <name>"
    // TODO
}

// Step 3: Create one Supplier per line of data/suppliers.csv with the map constructor:
//         new Supplier(supplierId: f[0], name: f[1], ...); rating is null when blank
def suppliers = []
// TODO


// Step 4: Print each supplier with country, local flag, lead days and rating band
// TODO


// Step 5: Print the best-rated supplier (ignore unrated), the local supplier names,
//         and the average lead time to 1 decimal place
// TODO

