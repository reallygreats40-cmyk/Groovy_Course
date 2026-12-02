// S74_Enums.groovy
// An enum is a fixed set of named values. Enums can have fields and methods.

enum OrderStatus {
    NEW('N', false), SHIPPED('S', false), DELIVERED('D', true), CANCELLED('C', true)

    final String code
    final boolean isFinal
    OrderStatus(String code, boolean isFinal) { this.code = code; this.isFinal = isFinal }

    static OrderStatus fromCode(String code) {           // look up by a code found in data
        values().find { it.code == code?.trim()?.toUpperCase() }
    }
}

println OrderStatus.values()                              // all values, in order
println OrderStatus.valueOf('SHIPPED')                    // by exact name
println "${OrderStatus.DELIVERED.code} final? ${OrderStatus.DELIVERED.isFinal}"

for (raw in ['n', ' D ', 'X']) {
    def status = OrderStatus.fromCode(raw)
    println "'${raw}' -> ${status ?: 'unknown code'}"
}

// Enums work naturally with switch, maps and sorting
def describe = { OrderStatus s ->
    switch (s) {
        case OrderStatus.NEW:                               return 'awaiting dispatch'
        case [OrderStatus.SHIPPED]:                         return 'on its way'
        case { it.isFinal }:                                return 'closed'
    }
}
println OrderStatus.values().collect { "${it}=${describe(it)}" }
def counts = [(OrderStatus.SHIPPED): 3, (OrderStatus.NEW): 5]
println counts.sort()                                     // sorted by declaration order
println "compare: ${OrderStatus.NEW < OrderStatus.DELIVERED}, ordinal ${OrderStatus.SHIPPED.ordinal()}"
