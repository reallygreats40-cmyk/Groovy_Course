// S79_Traits.groovy
// A trait is a reusable piece of behaviour AND state that classes can mix in.
// Unlike an interface, it can hold fields and full method bodies.

trait Audited {
    List<String> auditLog = []
    void audit(String event) { auditLog << "${getClass().simpleName}: ${event}".toString() }
}

trait SelfValidating {
    abstract List<String> problems()                  // each class supplies its own rules
    boolean isValid() { problems().isEmpty() }
}

trait Describable {
    abstract String summary()
    String describe() { "[${getClass().simpleName}] ${summary()}" }
}

class Delivery implements Audited, SelfValidating, Describable {
    String ref
    Integer parcels
    String summary() { "${ref}, ${parcels} parcel(s)" }
    List<String> problems() {
        def p = []
        if (!ref) p << 'missing reference'
        if (parcels == null || parcels < 1) p << 'parcels must be at least 1'
        p
    }
}

def d = new Delivery(ref: 'DL-1', parcels: 0)
d.audit('created')
println "valid? ${d.valid}  problems: ${d.problems()}"
d.parcels = 3
d.audit('parcels corrected to 3')
println "valid? ${d.valid}"
println d.describe()
println d.auditLog
println "Delivery is Audited? ${d instanceof Audited}"
