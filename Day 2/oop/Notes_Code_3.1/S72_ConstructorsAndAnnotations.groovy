// S72_ConstructorsAndAnnotations.groovy
// Constructors, and AST annotations that write common code for you.
import groovy.transform.*

class Contact {
    String name
    String email
    Contact(String name, String email) {           // explicit constructor
        this.name = name.trim()
        this.email = email?.trim()?.toLowerCase()
    }
    Contact(String name) { this(name, null) }       // another constructor, calling the first
}
def c1 = new Contact('  Ada Brown ', 'ADA@ACME.EXAMPLE')
def c2 = new Contact('Ben Carter')
println "${c1.name} <${c1.email}>, ${c2.name} <${c2.email}>"

// @Canonical = @ToString + @EqualsAndHashCode + @TupleConstructor
@Canonical
class Location {
    String city
    String postcode
}
def a = new Location('Leeds', 'LS1 4AP')
def b = new Location(city: 'Leeds', postcode: 'LS1 4AP')
println "${a}  equal? ${a == b}  in a set: ${([a, b] as Set).size()} element(s)"

// @Immutable: values cannot change after creation (safe to share)
@Immutable
class GeoPoint {
    BigDecimal lat
    BigDecimal lon
}
def p = new GeoPoint(lat: 53.80, lon: -1.55)
try {
    p.lat = 0
} catch (ReadOnlyPropertyException e) {
    println "${p} cannot be changed: ${e.class.simpleName}"
}
